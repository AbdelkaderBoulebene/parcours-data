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
- **À retenir :** un remote = un nom + une URL. Vérifier l'URL avec `git remote -v` avant de push.
- **Suite :** faire l'exercice 1 de 00 	Test diagnostic, puis ensuite Commencer l'étape 01 SQL, Bash & Git
