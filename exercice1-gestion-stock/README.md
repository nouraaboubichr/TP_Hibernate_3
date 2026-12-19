# Exercice 1 — Gestion de stock

Entités : Categorie, Produit, Commande, LigneCommandeProduit.
Services : CategorieService, ProduitService, CommandeService, LigneCommandeService (alias de LigneCommandeProduitService).

## Fonctionnalités
- CRUD sur les quatre entités.
- Produits classés par catégorie.
- Produits distincts commandés entre deux dates inclusives.
- Détail d'une commande : référence, prix unitaire, quantité.
- Requête nommée Produit.prixSuperieur100 (strictement > 100 DH).

Le programme ma.projet.test.MainTest crée une catégorie, trois produits, une commande et trois lignes. Sur une base vide, le premier identifiant de commande est généralement 1, plutôt que 4 (l'exemple de l'énoncé).

## Vérification phpMyAdmin
```sql
USE db_gestion_stock;
SELECT * FROM categories;
SELECT * FROM produits;
SELECT * FROM commandes;
SELECT * FROM lignes_commande;
SELECT c.id AS commande, c.date_commande, p.reference, p.prix, l.quantite
FROM lignes_commande l
JOIN commandes c ON c.id = l.commande_id
JOIN produits p ON p.id = l.produit_id;
```

Résultat attendu du détail de la commande : ES12 (120 DH, 7), ZR85 (100 DH, 14), EE85 (200 DH, 5).
