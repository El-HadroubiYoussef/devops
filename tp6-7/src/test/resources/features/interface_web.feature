# language: fr
@ui
Fonctionnalité: Interface web de gestion des étudiants

Scénario: Affichage de la liste des étudiants
    Soit je suis sur la page d'accueil
    Alors je vois un étudiant avec le nom "Alice" et l'email "alice@univ.fr"

Scénario: Ajout d'un étudiant via l'interface
    Soit je suis sur la page d'accueil
    Quand j'ajoute l'étudiant "Bob" avec l'email "bob@univ.fr"
    Alors le message "Étudiant ajouté" est affiché
    Et je vois un étudiant avec le nom "Bob" dans la liste

Scénario: Supprimer un étudiant
    Soit un étudiant existe avec le nom "Charlie" et l'email "charlie@univ.fr"
    Et je suis sur la page d'accueil
    Quand je supprime l'étudiant d'email "charlie@univ.fr"
    Alors je ne vois pas d'étudiant avec l'email "charlie@univ.fr" dans la liste
