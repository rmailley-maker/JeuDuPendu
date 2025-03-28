# Conseils d'écriture de code Java

## Utiliser la syntaxe markdown dans la javadoc

- la mise à niveau vers Java 23 nous permet d'utiliser une syntaxe plus
  légère pour écrire de la documentation, sans balises HTML intempestives


## `null`, c'est nul

- considérer qu'un Objet par défaut ne peut être `null`, sauf si il est annoté
  avec `@Nullable`
- n'utiliser un `null` qu'en cas de nécessité (utilisation d'une bibliothèque
  tierce, typiquement)
- si vraiment un `null` doit être géré, l'enrober dans un type Optional si
  possible (avec `Option.fromNullable`)

## Utiliser `Optional` autant que possible

- _pour faire quoi ?_  il permet de rendre explicite une opération qui peut
  potentiellement échouer et force à traiter les deux cas possibles
- _comment ?_ possibilité de construction multiples (`fromNullable`, `of`,
  `empty`, etc)
- _pourquoi ?_ deux raisons:
    * pleins de méthodes qui suivent une interface fonctorielle pour agir
      sur la valeur encapsulée par `Optional` sans avoir à traiter des deux
      cas (`map`, `ifPresent`, `filter`, etc)
    * une méthode `flatMap` qui suit une interface monadique pour chaîner des
      opérations qui peuvent échouer, ce qui est orthogonal à la bibliothèque
      de flux de Java (voir Java Stream)
- conseil: en général une fonction retourne un `Optional`. Si vous écrivez une
  fonction avec un `Optional` en argument, c'est probablement une conception
  erronné.

## `Optional` avec un contexte d'échec

- `Optional` peut représenter un échec sans préciser le contexte d'échec
- si un contexte est nécessaire (par exemple pour une fonction qui peut échouer
  pour plusieurs raisons et où chaque cas doit être traité), utiliser une
  exeption vérifiée au lieu d'un type `Optional`
- si le code utilise des lambdas ou des structures non adaptées à la levée
  d'exceptions vérifiées, écrire une classe scellée monadique émulant le
  comportement d'un `Result` en Rust ou `Either` en haskell pour pouvoir
  bénificier d'un chaînage monadique et d'un filtrage de motif avec `switch`

## Écrire des types algébriques

- utiliser le moins possible de classes Java et privilégier l'écriture de types
  de donnée algébriques somme et produit
    * pour les types produits, utiliser un `Record`
    * pour les types somme, utiliser une `Enum` ou un `Record`
- limiter les valeurs possibles en utilisant une classe scellée ou une
  interface scellée
- _pourquoi ?_ pour encoder les invariants dans le système de type et
  bénificier
  d'un filtrage de motif (pattern matching) gratuit en prime avec `switch`
- _c'est du charabia ?_ lire cet [article][article_java_21]

[article_java_21]: https://java.developpez.com/actu/350373/-Java-21-me-fait-a-nouveau-aimer-Java-il-presente-quelques-points-forts-notamment-la-prise-en-charge-des-motifs-d-enregistrement-par-Raghav-Shankar/
