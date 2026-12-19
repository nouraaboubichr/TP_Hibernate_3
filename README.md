# TP Hibernate — 3 exercices corrigés

Trois projets Java Maven **indépendants**. Il faut ouvrir chaque dossier séparément dans IntelliJ IDEA.

| Projet | Base MySQL |
| --- | --- |
| exercice1-gestion-stock | db_gestion_stock |
| exercice2-gestion-projets | db_gestion_projets |
| exercice3-gestion-etat-civil | db_etat_civil |

## Prérequis

- JDK 11 ou supérieur (Java 17 recommandé pour le TP).
- IntelliJ IDEA ou Eclipse avec Maven.
- XAMPP avec MySQL/MariaDB démarré.

## Étapes de lancement

1. Décompresser ce ZIP.
2. Démarrer MySQL dans XAMPP, puis ouvrir http://localhost/phpmyadmin/.
3. Importer le fichier `database.sql` de chacun des trois projets dans phpMyAdmin (ou exécuter sa requête CREATE DATABASE dans l'onglet SQL).
4. Dans IntelliJ, choisir **File > Open**, puis sélectionner le dossier de l'exercice (ou son pom.xml). Charger les dépendances Maven.
5. Dans `src/main/resources/application.properties`, vérifier l'adresse (localhost:3306), le nom de la base, l'utilisateur root et le mot de passe (vide par défaut dans XAMPP). Ne jamais publier un vrai mot de passe sur GitHub.
6. Exécuter la méthode main de `src/main/java/ma/projet/test/MainTest.java`. Alternative dans le terminal du projet : `mvn compile exec:java`.
7. Les tables sont créées automatiquement grâce à `hibernate.hbm2ddl.auto=update` et les données de démonstration sont insérées. Ne lancer MainTest qu'une fois si vous voulez des résultats sans données répétées.
8. Retourner dans phpMyAdmin pour consulter les tables. Les commandes SELECT utiles sont indiquées dans le README de chaque projet.

## Tester

Exécuter `mvn test` depuis chacun des trois dossiers. Les tests JUnit utilisent Hibernate et une base H2 en mémoire isolée, sans modifier MySQL. Pour une validation MySQL réelle, exécuter également MainTest et consulter les tables dans phpMyAdmin.

<img width="615" height="326" alt="image" src="https://github.com/user-attachments/assets/3319c8a0-8ddf-433d-8151-344e4be5d9e8" />

## Choix techniques

- Hibernate 5.6.15.Final et annotations javax.persistence comme dans le TP précédent.
- IDao<T> définit les méthodes create, update, delete, getById et getAll.
- GenericDao<T> mutualise les transactions Hibernate et le rollback.
- Les services héritent des opérations CRUD et ajoutent les requêtes spécifiques.
- Les classes d'association reçoivent un identifiant technique int pour respecter le contrat IDao et assurer un CRUD simple ; une contrainte d'unicité protège les associations métier.
- Les dates utilisent java.time.LocalDate. Les bornes des recherches sont inclusives.
- Les données de démonstration de l'état civil sont fictives.
