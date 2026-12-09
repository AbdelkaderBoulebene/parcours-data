# 00 — Test diagnostic

But : savoir honnêtement où j'en suis. Ce n'est pas un examen.

**Règles :** pas d'IA, documentation autorisée, environ 2 h. Je note où je bloque.

---

## Exercice 1 — Python de base (~20 min)

Avec le fichier [`ventes.csv`](ventes.csv), écrire `exercice1.py`, qui affiche le **chiffre d'affaires total par produit**, trié du plus élevé au plus faible. Pour l'instant, ignorer la ligne dont la quantité est vide.

## Exercice 2 — SQL (~30 min)

Dans `exercice2.sql`, avec SQLite :

Créer deux tables et y insérer :
- **clients** : (1, Amine, Strasbourg), (2, Julie, Lyon), (3, Marc, Strasbourg), (4, Sofia, Paris)
- **commandes** (id, client_id, date, montant) : (1, 1, 2026-11-01, 120), (2, 1, 2026-11-15, 80), (3, 2, 2026-11-03, 200), (4, 3, 2026-11-20, 45)

Puis écrire les requêtes qui donnent :
1. La liste des clients de Strasbourg.
2. Le montant total dépensé par chaque client, trié par ordre décroissant.
3. Les clients qui n'ont passé **aucune** commande.
4. Pour chaque ville, le nombre de commandes et le panier moyen.

## Exercice 3 — Mini-pipeline (~45 min)

Dans `exercice3.py`, reprendre `ventes.csv` et :
1. **Nettoyer** : supprimer les lignes sans quantité et les doublons exacts, harmoniser les noms de produits (« Écran » / « écran »), mettre les dates au format `AAAA-MM-JJ`.
2. **Charger** le résultat dans une table SQLite.
3. **Interroger** la table avec une requête SQL qui donne le chiffre d'affaires par jour.

## Questions à l'écrit (~10 min)

Dans `reponses.md`, avec mes propres mots, sans rien chercher :
1. Quelle différence entre `INNER JOIN` et `LEFT JOIN` ?
2. À quoi servent une clé primaire et une clé étrangère ?
3. En Python, quand utiliser une liste plutôt qu'un dictionnaire ?
4. Que se passe-t-il si je lance l'exercice 3 deux fois de suite ? Est-ce un problème ?
5. Pourquoi nettoyer les données avant de les charger plutôt qu'après ?

---

## 📊 Mon résultat

| Partie | ✅ Seul | 📖 Avec la doc | ❌ Bloqué |
|--------|--------|---------------|----------|
| Exercice 1 | 📖 | 📖 | 📖 |
| Exercice 2 | | | |
| Exercice 3 | | | |
| Questions | | | |

**Ce que je dois travailler en priorité :**
