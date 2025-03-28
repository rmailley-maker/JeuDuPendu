# Aide-mémoire et processus de travail avec git


## Merge vs rebase

On privilégiera le rebasage pour ce projet pour conserver un historique
le plus linéaire possible et des validations claires sur la branche `master`.


## Je veux travailler sur une fonctionnalité

Je crée de préférence une branche pour pouvoir la partager et la modifier à
ma guise, sans toucher à `master`:

```shell
git switch --create ma-fonctionnalité
# je code dans mon_programme.java
git add mon_programme.java
# utilisez l'argument -v pour vérifier la validation pendant son écriture
git commit -v
# je pousse ma branche locale ma-fonctionnalité sur la branche distante feat
git push origin ma-fonctionnalité:feat
# pour pousser la branche courante sur une branche distante de même nom, on
# peut utiliser le raccourci suivant:
git push origin HEAD
```


## Je veux tirer les dernières validations de `master`

Il vaut mieux ne pas utiliser le tout-en-un `git pull` mais décomposer les
commandes en deux.

Si ma branche est juste en retard et n'introduit pas de divergences, je
peux fusionner directement.

```shell
# tire toutes les branches distantes sur mes copies locales des branches
# distantes
git fetch --all
# rebase ma branche courante sur la branche distante origin/master.
# comme ma branche courante est en retard, c'est similaire à une fusion
# classique de branche
git rebase origin/master
```

> Techniquement, s'il n'y a pas de divergence, on peut aussi fusionner de façon
> classique (`git merge origin/master`).
> En effet, par défaut, si la fusion n'introduit pas de conflit, git
> fait une opération dîte de "fast-forward" et ne crée pas la validation
> supplémentaire de fusion, résultant en un graphe linéaire similaire à un
> rebasage. Si vous n'êtes pas sûr de votre coup, n'utilisez jamais
> `git merge` et privilégiez `git rebase` pour conserver un historique clair.

Si ma branche introduit des divergences parce que j'ai validé des
changements entre temps, je règle les conflits en synchronisant ma branche
locale sur la branche distante sans tenir compte des divergences, puis
j'ajoute mes validations par la suite: c'est le rebasage.

```shell
# tire toutes les branches distantes sur mes copies locales des branches
# distantes
git fetch --all
git rebase origin/master
# résolution des conflits en éditant les fichiers concernés
git add mon_fichier_qui_est_en_conflit.java
git rebase --continue
```


## Je ne suis pas sûr de moi et veux intégrer ma fonctionnalité à `master`

Poussez votre branche de fonctionnalité sur gitlab et demandez à 
quelqu'un d'autre de l'intégrer à `master` à votre place.


## Je suis sûr de moi et veux intégrer ma fonctionnalité à `master`

```shell
git switch ma-branche-de-fonctionnalité
# cherche les mise à jour potentielles de master
git fetch --all
# re-linéarise mon historique sur la branche master distante si besoin
git rebase origin/master
# pousse mes changements de ma branche locale vers master
git push origin HEAD:master
# synchronise mon master local et détruit ma branche locale inutile
git switch master
git rebase ma-branche-de-fonctionnalité
git branch -D ma-branche-de-fonctionnalité
# détruit ma branche distante inutile si elle a été poussée par le passé
git push origin -d ma-branche-de-fonctionnalité
```


## Je veux modifier le message de ma dernière validation

```shell
git commit --amend
```


## Je veux modifier ma dernière validation

```shell
# edition des fichiers avec les modifications à ajouter
git commit -av --amend
```


## Je veux modifier une validation passée spécifique

Il faut faire un rebasage interactif pour réécrire l'historique.
On suppose ici que la validation visée se trouve 4 commits en aval de `HEAD`.

```shell
git rebase --interactive HEAD~4
# écrire 'edit' à la place de 'pick' à côté de la validation cible
# effectuer les modifications voulues
git add mon_fichier_modifié.java
git rebase --continue
```


## Je veux créer une nouvelle branche locale à partir d'une branche distante

```shell
git switch -c nouvelle-branche-locale origin/branche-distante
```


## J'ai des modifications non validées et je ne peux pas rebaser

Apprendre à utiliser `git stash` pour isoler les changements non validés et
les réappliquer plus tard. Une autre solution consiste à valider les
changements de façon un peu crade (`git commit -av -m 'changes'`) puis une
fois le rebasage effectué, réécrire l'historique avec `git rebase -i` pour
le nettoyer.
