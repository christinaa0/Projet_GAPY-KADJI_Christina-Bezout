package com.example.proxibanque.service;

import com.example.proxibanque.dto.MontantDto;
import com.example.proxibanque.dto.VirementDto;
import com.example.proxibanque.entity.Client;
import com.example.proxibanque.entity.CompteCourant;
import com.example.proxibanque.entity.CompteEpargne;
import com.example.proxibanque.exception.SoldeInsuffisantException;
import com.example.proxibanque.repository.ClientRepository;
import com.example.proxibanque.repository.CompteRepository;
import com.example.proxibanque.repository.OperationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Volontairement sans @Transactional : la transaction du test englouterait
 * celle du service et masquerait le rollback que l'on cherche justement a verifier.
 */
@SpringBootTest
class OperationServiceTest {

    @Autowired
    private OperationService operationService;
    @Autowired
    private ClientRepository clientRepository;
    @Autowired
    private CompteRepository compteRepository;
    @Autowired
    private OperationRepository operationRepository;

    private Long courantId;
    private Long epargneId;

    @BeforeEach
    void preparerUnClientAvecDeuxComptes() {
        operationRepository.deleteAll();
        clientRepository.deleteAll();

        Client client = new Client();
        client.setNom("Durand");
        client.setPrenom("Alice");

        CompteCourant courant = new CompteCourant();
        courant.setNumeroCompte("PB-COURANT");
        courant.setSolde(new BigDecimal("200.00"));

        CompteEpargne epargne = new CompteEpargne();
        epargne.setNumeroCompte("PB-EPARGNE");
        epargne.setSolde(new BigDecimal("1000.00"));

        client.ajouterCompte(courant);
        client.ajouterCompte(epargne);
        clientRepository.save(client);

        courantId = courant.getId();
        epargneId = epargne.getId();
    }

    @Test
    void leVirementDeplaceLeMontantEntreLesDeuxComptes() {
        operationService.virer(new VirementDto(epargneId, courantId, new BigDecimal("300.00")));

        assertThat(solde(epargneId)).isEqualByComparingTo("700.00");
        assertThat(solde(courantId)).isEqualByComparingTo("500.00");
        assertThat(operationRepository.count()).isEqualTo(1);
    }

    @Test
    void leVirementEstAnnuleEnEntierSiLeSoldeEstInsuffisant() {
        VirementDto dto = new VirementDto(epargneId, courantId, new BigDecimal("5000.00"));

        assertThatThrownBy(() -> operationService.virer(dto))
            .isInstanceOf(SoldeInsuffisantException.class);

        assertThat(solde(epargneId)).isEqualByComparingTo("1000.00");
        assertThat(solde(courantId)).isEqualByComparingTo("200.00");
        assertThat(operationRepository.count()).isZero();
    }

    @Test
    void leCompteCourantEstDebitableJusquAuDecouvertAutorise() {
        // 200 de solde + 1000 de decouvert = 1200 debitables, pas un centime de plus
        operationService.debiter(courantId, new MontantDto(new BigDecimal("1200.00")));
        assertThat(solde(courantId)).isEqualByComparingTo("-1000.00");

        assertThatThrownBy(() ->
            operationService.debiter(courantId, new MontantDto(new BigDecimal("0.01"))))
            .isInstanceOf(SoldeInsuffisantException.class);
        assertThat(solde(courantId)).isEqualByComparingTo("-1000.00");
    }

    @Test
    void leCompteEpargneNAutoriseAucunDecouvert() {
        assertThatThrownBy(() ->
            operationService.debiter(epargneId, new MontantDto(new BigDecimal("1000.01"))))
            .isInstanceOf(SoldeInsuffisantException.class);

        operationService.debiter(epargneId, new MontantDto(new BigDecimal("1000.00")));
        assertThat(solde(epargneId)).isEqualByComparingTo("0.00");
    }

    private BigDecimal solde(Long compteId) {
        return compteRepository.findById(compteId).orElseThrow().getSolde();
    }
}
