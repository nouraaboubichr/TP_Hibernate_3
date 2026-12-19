# Exercice 2 — Gestion de projets

Entités : Employe, Projet (chefProjet), Tache (projet), EmployeTache (affectation avec dates réelles).

## Fonctionnalités
- CRUD sur les quatre entités.
- Tâches réalisées par un employé, projets dirigés par un employé.
- Tâches planifiées et dates réelles par projet.
- Une tâche est considérée comme réalisée si ses deux dates réelles sont renseignées. La recherche entre deux dates retient les affectations intégralement comprises dans la période.
- Requête nommée Tache.prixSuperieur1000.
- Coût global : somme des prix des tâches du projet.
- Durée réelle : somme des durées écoulées par affectation employé-tâche (jours-personnes, sans compter le jour de fin).

MainTest insère un projet, deux employés et trois tâches avec dates réelles. Les numéros sont générés automatiquement.

## Vérification phpMyAdmin
```sql
USE db_gestion_projets;
SELECT * FROM employes;
SELECT * FROM projets;
SELECT * FROM taches;
SELECT * FROM employes_taches;
SELECT p.nom AS projet, t.nom AS tache, et.date_debut_reelle, et.date_fin_reelle
FROM employes_taches et
JOIN taches t ON t.id = et.tache_id
JOIN projets p ON p.id = t.projet_id;
```

Coût global de l'exemple : 5700 DH. Durée réelle cumulée : 30 jours-personnes.
