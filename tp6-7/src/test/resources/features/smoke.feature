# language: fr
@smoke
Fonctionnalité: Smoke test de l'application

Scénario: Vérification de base de l'ajout d'un étudiant
    Soit je suis sur la page d'accueil
    Quand j'ajoute depuis l'interface un étudiant avec un email unique
    Alors l'étudiant ajouté apparaît dans la liste affichée
