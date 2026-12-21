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


### 2026-12-12 · Démarrage de l'étape 01 (freeCodeCamp)
**Technologies :** Git, GitHub Codespaces, freeCodeCamp, CodeRoad
**Durée :** 1 h 15

- **Objectif :** démarrer la certification freeCodeCamp *Relational Databases* et mettre en place l'environnement de travail.
- **Réalisé :**
  - Création d'une branche dédiée à l'étape 01, à partir de `main`.
  - Module « Éditeurs de code » terminé (5/5), soit 5 étapes sur 64 de la certification.
  - Configuration de GitHub Codespaces : génération du jeton freeCodeCamp et ajout du secret `CODEROAD_WEBHOOK_TOKEN` dans GitHub, pour que ma progression soit enregistrée.
  - Lancement du premier atelier, *Learn Bash by Building a Boilerplate*.
- **Difficultés et résolution :**
  - Le Codespace avait chargé le mauvais tutoriel (un projet Node.js au lieu de Bash). Je l'ai repéré grâce aux fichiers du projet (`package.json`, `server.js`). J'ai supprimé le Codespace, en ai recréé un propre, puis chargé le bon tutoriel en collant l'URL du `tutorial.json` dans CodeRoad.
  - Le cours est en anglais : j'utilise la traduction pour les leçons sur le site, et je lis directement en anglais dans CodeRoad.
- **À retenir :**
  - Une nouvelle branche se crée toujours à partir de `main`, la branche de référence.
  - Un secret (jeton, mot de passe) ne se met jamais dans un fichier ni dans un commit : on le range dans un gestionnaire de secrets, comme les secrets Codespaces de GitHub.
  - Pour les ateliers, deux options : Codespaces (rien à installer, mais un quota d'heures) ou une installation locale avec Docker.
- **Suite :** continuer l'atelier *Learn Bash by Building a Boilerplate*. Exercice 2 du diagnostic (SQL) reporté : à faire plus tard comme bilan.

### 2026-12-14 · Atelier Bash : Build a Boilerplate
**Technologies :** Bash, GitHub Codespaces, CodeRoad
**Durée :** 1 h 50

- **Objectif :** terminer le premier atelier de la certification, *Learn Bash by Building a Boilerplate*.
- **Réalisé :**
  - Atelier terminé (166 étapes) et validé sur freeCodeCamp : 11 étapes sur 64 de la certification.
  - Construction de l'arborescence d'un modèle de site web, uniquement en ligne de commande : création, copie, déplacement, renommage et suppression de fichiers et de dossiers.
- **Difficultés et résolution :**
  - Le cours est en anglais dans CodeRoad : j'ai utilisé une traduction française des consignes, ouverte à côté.
  - Certaines consignes ne se validaient pas tout de suite : il faut bien être dans le bon dossier (vérifier le prompt) et, avec `more`, aller jusqu'au bout du fichier.
- **À retenir :**
  - Se repérer : `pwd` (où suis-je ?), `ls` (que contient ce dossier ?), avec `-l` pour le détail et `-a` pour voir aussi les fichiers cachés.
  - Se déplacer : `cd dossier`, `cd ..` pour remonter d'un niveau, `cd ../..` pour deux niveaux. `.` désigne le dossier courant.
  - Lire et afficher : `more fichier`, `echo texte`, `echo texte >> fichier` pour écrire à la fin d'un fichier, `clear` pour vider le terminal.
  - Créer : `mkdir dossier`, `touch fichier`.
  - Copier, déplacer, renommer : `cp source destination`, `mv` qui sert à la fois à déplacer et à renommer.
  - Supprimer : `rm fichier`, `rmdir dossier` (seulement s'il est vide), `rm -r dossier` pour un dossier et tout son contenu. Attention : pas de corbeille, c'est définitif.
  - Chercher : `find` affiche l'arborescence, `find -name nom` cherche un fichier ou un dossier.
  - Presque toutes les commandes ont une option `--help` qui explique ce qu'elles savent faire.
- **Suite :** révision des commandes Bash, puis le quiz (18 bonnes réponses sur 20 pour le valider).


### 2026-12-17 · Révision et quiz Bash
**Technologies :** Bash
**Durée :** 20 min

- **Objectif :** terminer le module « Bash Fundamentals ».
- **Réalisé :** révision des commandes Bash, puis quiz réussi avec 20 bonnes réponses sur 20. Module terminé (8/8), soit 13 étapes sur 64 de la certification.
- **À retenir :** les commandes vues dans l'atelier *Build a Boilerplate* sont acquises : je les ai retrouvées sans aide pendant le quiz.
- **Suite :** module « SQL and PostgreSQL ».

### 2026-12-18 → 2026-12-21 · Théorie SQL et PostgreSQL
**Technologies :** SQL, PostgreSQL, psql, pgAdmin
**Durée :** 1 h 25 (2 séances)

- **Objectif :** suivre la partie théorie du module « SQL et PostgreSQL ».
- **Réalisé :**
  - Les 8 leçons de théorie validées : 21 étapes sur 64 de la certification.
  - Mise en pratique sur mon PostgreSQL local, avec le PSQL Tool de pgAdmin : création d'une base, d'une table `dogs`, et insertion de données.
- **Difficultés et résolution :**
  - `psql` n'était pas reconnu dans PowerShell : PostgreSQL n'est pas dans le PATH. J'ai utilisé le PSQL Tool de pgAdmin à la place.
  - J'avais laissé les chevrons `< >` dans la commande : ils indiquent seulement où mettre ses valeurs dans la documentation.
  - Une commande sans `;` s'enchaînait avec la suivante : le prompt `-#` signifie que psql attend la suite.
  - Ma table avait été créée dans la base `postgres` au lieu de `freecodecamp` : il faut toujours regarder le prompt.
- **À retenir :**
  - Les commandes SQL se terminent par `;`. Les commandes psql (`\l`, `\c`, `\dt`, `\d`, `\r`) n'en ont pas besoin.
  - Les utilisateurs PostgreSQL s'appellent des rôles. Le mien est `postgres`.
  - PostgreSQL met les noms en minuscules : on écrit en snake_case.
  - `CREATE DATABASE`, `CREATE TABLE`, `INSERT INTO … VALUES …`, `DROP TABLE`, `DROP DATABASE`.
- **Suite :** l'atelier « Créer une base de données de personnages de jeux vidéo ».