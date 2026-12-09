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


### 2026-12-07 → 2026-12-09 · Diagnostic, exercice 1 (Java)
**Technologies :** Java, Git
**Durée :** environ 4 h 30 (2 séances)

- **Objectif :** calculer le chiffre d'affaires total par produit à partir de `ventes.csv`, trié du plus élevé au plus faible, en ignorant la ligne sans quantité.
- **Réalisé :** programme complet en Java pur, sans framework, réalisé étape par étape avec guidage : lecture du fichier, découpage des lignes, calcul avec `BigDecimal`, cumul par produit dans une `Map`, normalisation des noms de produits, tri et affichage.
- **Difficultés et résolution :**
  - Je ne savais plus écrire un programme Java hors de Spring Boot. J'ai réappris la méthode `main`, le rôle de `static` et la compilation en ligne de commande (`javac` / `java`).
  - Le bouton Run de VS Code échouait (package invalide généré automatiquement à partir du nom de dossier). J'ai supprimé la ligne `package` et lancé le programme depuis le terminal.
  - `NoSuchFileException` : le chemin relatif dépend du dossier depuis lequel on lance le programme, pas de l'emplacement du fichier `.java`.
  - Je me suis retrouvé deux fois avec une map vide, à cause d'un `if` qui n'ajoutait jamais la première occurrence d'un produit. J'ai corrigé avec un `else`.
  - « Écran » et « écran » étaient comptés comme deux produits. J'ai normalisé les noms avec `toUpperCase()`.
- **À retenir :**
  - `try`/`catch` : si une ligne du `try` lance une exception, Java saute directement au `catch`. Les exceptions forment une famille : `NoSuchFileException` est une `IOException`, qui est une `Exception`.
  - `BigDecimal` pour l'argent : pas d'opérateurs `+` ou `*`, on utilise `add()` et `multiply()`.
  - Tableau = taille fixe, `List` = taille variable et ordonnée, `Set` = sans doublon et sans ordre, `Map` = clé → valeur, `Map.Entry` = une seule paire clé → valeur.
  - Interface (`List`, `Map`) = un contrat ; implémentation (`ArrayList`, `HashMap`) = la version concrète qu'on crée avec `new`.
  - Une `Map` ne se trie pas : on passe par une liste de paires (`entrySet()`), triée avec une lambda et `compareTo`.
  - Certaines méthodes modifient l'objet (`sort`, `remove`, `put`, qui renvoient souvent `void`), d'autres renvoient une nouvelle valeur (`toUpperCase`, `add`) qu'il faut récupérer.
- **Suite :** remplir le bilan du diagnostic, puis l'exercice 2 (SQL).
