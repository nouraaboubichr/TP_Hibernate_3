# Exercice 3 — Gestion de l'état civil

Entités : Personne, Homme, Femme et Mariage (package ma.projet.beans).
Héritage JPA JOINED : personnes, hommes et femmes. Mariage contient deux clés étrangères, homme_id et femme_id. Une date_fin NULL représente un mariage en cours.

## Fonctionnalités
- CRUD pour Homme, Femme, Mariage.
- MainTest crée 10 femmes et 5 hommes, puis les mariages fictifs.
- Liste des femmes, femme la plus âgée, épouses d'un homme.
- Requête native nommée Mariage.nombreEnfants.
- Requête HQL nommée Mariage.femmesMarieesDeuxFois.
- Criteria : nombre d'hommes associés à exactement quatre épouses distinctes dans la période.
- Mariages en cours et terminés avec dates et nombre d'enfants.

### Interprétation des dates
Un mariage recouvre la période si sa date de début est avant ou égale à la fin de la période et sa date de fin est absente ou postérieure/égale au début de la période. Les quatre épouses distinctes ne sont pas nécessairement simultanées. Le diagramme ne contient pas d'entités Enfant ou de dates de naissance des enfants : le nombre d'enfants entre deux dates est donc calculé à partir du total nbrEnfant des mariages recouvrant la période, et non des naissances individuelles.

## Vérification phpMyAdmin
```sql
USE db_etat_civil;
SELECT * FROM personnes;
SELECT * FROM hommes;
SELECT * FROM femmes;
SELECT * FROM mariages;
SELECT CONCAT(h.nom, ' ', h.prenom) AS homme,
       CONCAT(f.nom, ' ', f.prenom) AS femme,
       m.date_debut, m.date_fin, m.nbr_enfant
FROM mariages m
JOIN personnes h ON h.id = m.homme_id
JOIN personnes f ON f.id = m.femme_id;
```

Sur une base vide, l'exemple affiche 10 femmes, une femme mariée deux fois et un homme ayant quatre épouses distinctes dans la période 1989–2020.
