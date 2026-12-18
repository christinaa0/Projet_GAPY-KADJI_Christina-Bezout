package com.example.proxibanque.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RessourceIntrouvableException.class)
    public ProblemDetail handleRessourceIntrouvable(RessourceIntrouvableException ex) {
        return probleme(HttpStatus.NOT_FOUND, "Ressource introuvable", ex.getMessage());
    }

    @ExceptionHandler(SoldeInsuffisantException.class)
    public ProblemDetail handleSoldeInsuffisant(SoldeInsuffisantException ex) {
        return probleme(HttpStatus.UNPROCESSABLE_ENTITY, "Solde insuffisant", ex.getMessage());
    }

    private ProblemDetail probleme(HttpStatus status, String titre, String detail) {
        ProblemDetail probleme = ProblemDetail.forStatusAndDetail(status, detail);
        probleme.setTitle(titre);
        return probleme;
    }
}
