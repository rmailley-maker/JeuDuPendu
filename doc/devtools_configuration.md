# Configuration des outils de développement

Avant de commencer à écrire du code pour le projet, configurer ces programmes
est probablement une bonne idée pour respecter les conventions et faciliter
l'intégration avec le code existant.

## Éditeur de texte / Formatage de code

- écriture des fichiers en utf-8
- les fins de ligne des validations ne contiennent pas de retour chariot
  (voir `git config core.autocrlf` ou configurer son éditeur)
- taille limite des lignes: 100 caractères
- formatage du code Java avec eclipse à chaque sauvegarde (à activer dans
  Fenetre -> Preference -> Java -> Editer -> Sur une sauvegarde ->
  Reformater le code)
- normalisation du formattage des fichiers avec `.editorconfig`

## Git

- mettre à jour si nécessaire le fichier de configuration local de git
  (ex: `git config --local user.name "DOE John"`,
       `git config --local user.email "john.doe@univ-lorraine.fr"`)
- privilégier le rebasage par défaut: `git config --local pull.rebase true`
- configurer l'éditeur de git: `git config --global core.editor "vim"`
- générer un jeton d'API pour pousser/tirer les modifications plus facilement
  dans l'interface gitlab et l'ajouter dans `.git/config`. ex:

```
[remote "origin"]
	url = https://john:jeton_gitlab@gitlab.univ-lorraine.fr/john/depot.git
	fetch = +refs/heads/*:refs/remotes/origin/*
```

## Markdown

- installer un plugin eclipse pour markdown ou un simple utilitaire comme
  `python-markdown` ou `bat` pour l'affichage du document
- privilégier la syntaxe markdown pour écrire des fichiers textuels en langue
  naturelle, comme ce fichier ou les blocs de documentation javadoc


## PlantUML

- utilisation de [PlantUML](https://plantuml.com/) si besoin de créer
  des diagrammes (UML ou autres)
