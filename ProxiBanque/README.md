# PROJET Proxi Banque

API REST de gestion de clients, de comptes et d'opérations bancaires.

Spring Boot 4 / Java 21 / H2 en mémoire.

## Lancer

```bash
./mvnw spring-boot:run
```

* Swagger : http://localhost:8080/swagger-ui/index.html
* Console H2 : http://localhost:8080/h2-console (`jdbc:h2:mem:proxibanque`, user `sa`, pas de mot de passe)

## Ce qui est fait

### Clients
Création, lecture, liste, modification, suppression.
Supprimer un client supprime ses comptes et ses opérations.

| | |
|---|---|
| `POST` | `/api/clients` |
| `GET` | `/api/clients` |
| `GET` | `/api/clients/{id}` |
| `PUT` | `/api/clients/{id}` |
| `DELETE` | `/api/clients/{id}` |

### Comptes
Deux types, en héritage : **compte courant** (découvert autorisé de 1000 €) et **compte épargne** (taux 3 %, aucun découvert).
Le numéro de compte est généré par le serveur. Un compte peut être créé avec le client ou ajouté ensuite.

| | |
|---|---|
| `POST` | `/api/clients/{clientId}/comptes` |
| `GET` | `/api/clients/{clientId}/comptes` |
| `GET` | `/api/comptes/{id}` |

### Opérations
Crédit, débit et virement de compte à compte. Chaque mouvement est tracé et consultable.
Le virement est transactionnel : si le débit échoue, rien n'est modifié.

| | |
|---|---|
| `POST` | `/api/comptes/{compteId}/credit` |
| `POST` | `/api/comptes/{compteId}/debit` |
| `POST` | `/api/virements` |
| `GET` | `/api/comptes/{compteId}/operations` |

### Erreurs
Réponses au format `application/problem+json`.

| Code | Cas |
|---|---|
| 400 | données invalides, virement vers le même compte |
| 404 | client ou compte introuvable |
| 422 | solde insuffisant (découvert dépassé) |

## Pas fait

Agence, gérant, conseiller clientèle, cartes bancaires, simulation de crédit, gestion de patrimoine, audit.

## Tests

```bash
./mvnw verify
```
