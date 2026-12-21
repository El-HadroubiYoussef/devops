# language: fr
@api
Fonctionnalité: Gestion des étudiants via API

Scénario: Ajouter un étudiant valide
    Quand j'envoie une requête POST à "/api/etudiants" avec le corps:
        """
        { "nom": "Alice", "email": "alice@univ.fr" }
        """
    Alors le statut de la réponse est 201
    Et la réponse contient "Alice"

Scénario: Ajouter un étudiant avec un email déjà utilisé
    Soit un étudiant existe avec le nom "Bob" et l'email "bob@univ.fr"
    Quand j'envoie une requête POST à "/api/etudiants" avec le corps:
        """
        { "nom": "Bob2", "email": "bob@univ.fr" }
        """
    Alors le statut de la réponse est 400
    Et le message d'erreur est "Cet email est déjà utilisé"

Scénario: Ajouter un étudiant sans nom
    Quand j'envoie une requête POST à "/api/etudiants" avec le corps:
        """
        { "nom": "", "email": "charlie@univ.fr" }
        """
    Alors le statut de la réponse est 400
    Et le message d'erreur est "Le nom est obligatoire"

Plan du scénario: Ajouter un étudiant avec un email invalide
    Quand j'envoie une requête POST à "/api/etudiants" avec le corps:
        """
        { "nom": "Test", "email": "<email>" }
        """
    Alors le statut de la réponse est 400
    Exemples:
        | email        |
        | pas-un-email |
        | karim@       |
