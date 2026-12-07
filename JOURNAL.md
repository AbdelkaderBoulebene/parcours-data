# 📓 Journal d'apprentissage

Suivi de ma montée en compétences vers la data engineering : ce que je pratique, les difficultés rencontrées et ce que j'en retiens.

<!--
MODÈLE À COPIER (invisible sur GitHub)

### AAAA-MM-JJ · Titre court de la séance
**Technologies :** Git, SQL, Python…
**Durée :** XX min

- **Objectif :**
- **Réalisé :**
- **Difficultés et résolution :**
- **À retenir :**
- **Suite :**
-->

---

### 2026-12-07 · Mise en place du dépôt
**Technologies :** Git, GitHub
**Durée :** 20 min

- **Objectif :** publier le projet sur GitHub.
- **Réalisé :** initialisation du dépôt, premier commit et push vers GitHub.
- **Difficultés et résolution :** le push échouait à cause d'une mauvaise URL de remote. Après avoir lu le message d'erreur, j'ai trouvé dans `git remote -h` la commande `git remote set-url`, que j'ai utilisée avec le nom du remote (`origin`) et la bonne URL.
- **À retenir :**
  - Un remote = un nom + une URL. Vérifier l'URL avec `git remote -v` avant de push.
  - `origin` est le surnom de mon repo distant (sur GitHub), utilisé par mon git local à la place de l'URL complète.
  - `git commit` enregistre en local. Un message est obligatoire : `-m "message"` permet de l'écrire directement, sinon git ouvre un éditeur de texte.
  - Premier push : `git push -u origin main`. Le `-u` enregistre le lien entre ma branche locale `main` et la branche distante `origin/main`. Les fois suivantes, `git push` suffit.
  - Renommer la branche actuelle : `git branch -m nouveauNom`. Avec `-M` (majuscule), le renommage est forcé, même si une branche du même nom existe déjà, et elle est écrasée.
- **Suite :** faire l'exercice 1 de 00 	Test diagnostic, puis ensuite Commencer l'étape 01 SQL, Bash & Git
