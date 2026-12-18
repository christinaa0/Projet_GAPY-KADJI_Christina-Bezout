package com.example.proxibanque.service.impl;

import com.example.proxibanque.dto.MontantDto;
import com.example.proxibanque.dto.OperationResponseDto;
import com.example.proxibanque.dto.VirementDto;
import com.example.proxibanque.entity.Compte;
import com.example.proxibanque.entity.Operation;
import com.example.proxibanque.exception.OperationInvalideException;
import com.example.proxibanque.exception.RessourceIntrouvableException;
import com.example.proxibanque.mapper.OperationMapper;
import com.example.proxibanque.repository.CompteRepository;
import com.example.proxibanque.repository.OperationRepository;
import com.example.proxibanque.service.OperationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class OperationServiceImpl implements OperationService {
    private final CompteRepository compteRepository;
    private final OperationRepository operationRepository;
    private final OperationMapper operationMapper;

    public OperationServiceImpl(
        CompteRepository compteRepository,
        OperationRepository operationRepository,
        OperationMapper operationMapper
    ) {
        this.compteRepository = compteRepository;
        this.operationRepository = operationRepository;
        this.operationMapper = operationMapper;
    }

    @Override
    public OperationResponseDto crediter(Long compteId, MontantDto dto) {
        Compte compte = chargerPourMiseAJour(compteId);
        compte.crediter(dto.montant());
        return enregistrer(Operation.credit(compte, dto.montant()));
    }

    @Override
    public OperationResponseDto debiter(Long compteId, MontantDto dto) {
        Compte compte = chargerPourMiseAJour(compteId);
        compte.debiter(dto.montant());
        return enregistrer(Operation.debit(compte, dto.montant()));
    }

    @Override
    public OperationResponseDto virer(VirementDto dto) {
        if (dto.compteSourceId().equals(dto.compteDestinationId())) {
            throw new OperationInvalideException(
                "Le compte source et le compte destination doivent etre differents"
            );
        }

        // Verrouillage par identifiant croissant : deux virements croises
        // (A vers B et B vers A) ne peuvent pas s'interbloquer.
        Compte premier = chargerPourMiseAJour(
            Math.min(dto.compteSourceId(), dto.compteDestinationId()));
        Compte second = chargerPourMiseAJour(
            Math.max(dto.compteSourceId(), dto.compteDestinationId()));

        boolean sourceEnPremier = premier.getId().equals(dto.compteSourceId());
        Compte source = sourceEnPremier ? premier : second;
        Compte destination = sourceEnPremier ? second : premier;

        source.debiter(dto.montant());
        destination.crediter(dto.montant());

        return enregistrer(Operation.virement(source, destination, dto.montant()));
    }

    @Override
    @Transactional(readOnly = true)
    public List<OperationResponseDto> findByCompte(Long compteId) {
        if (!compteRepository.existsById(compteId)) {
            throw new RessourceIntrouvableException("Compte " + compteId + " introuvable");
        }
        return operationRepository.findByCompteId(compteId)
            .stream()
            .map(operationMapper::toResponseDto)
            .toList();
    }

    private Compte chargerPourMiseAJour(Long compteId) {
        return compteRepository.findByIdPourMiseAJour(compteId)
            .orElseThrow(() -> new RessourceIntrouvableException("Compte " + compteId + " introuvable"));
    }

    private OperationResponseDto enregistrer(Operation operation) {
        return operationMapper.toResponseDto(operationRepository.save(operation));
    }
}
