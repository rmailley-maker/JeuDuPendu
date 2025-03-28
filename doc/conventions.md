# Conventions d'écriture

## Langue

- par défaut, tout est écrit en francais (code, commits, ...)

## Format des validations(commits) git

- commence avec un verbe à l'impératif ou un substantif
- moins de 50 caractères pour la première ligne
- moins de 72 caractères pour les lignes suivantes
- deux sauts de lignes après le message de validation puis des détails sur la
  modification apportée si nécessaire

## Stratégie de fusion des validations

- la branche principale est définie comme `master`
- privilégier la création d'une branche thématique avant de travailler sur une
  fonctionnalité (`git switch -c mafonctionnalité`)
- fusion des conflits avec une stratégie de rebasage (`git rebase`) par défaut,
  utilisation d'une stratégie de fusion avec commit (`git merge`) si conflits
  trop nombreux ou fusion complexe entre de multiples branches
- requête de fusion à faire sur l'interface gitlab ou par email si le code est
  complexe ou si il y a une envie de commentaires/vérifications (merge request)

