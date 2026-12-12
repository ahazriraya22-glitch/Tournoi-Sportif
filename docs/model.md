# Modèle logique
```mermaid
erDiagram
 USER ||--o{ TOURNAMENT : organise
 USER ||--o{ TEAM : coach
 TOURNAMENT ||--o{ TEAM : contient
 TEAM ||--o{ PLAYER : inscrit
 TOURNAMENT ||--o{ GAME : programme
 TEAM ||--o{ GAME : participe
 USER ||--o{ GAME : arbitre
 GAME ||--o{ EVENT : contient
 PLAYER ||--o{ EVENT : produit
```
Les relations sont représentées par identifiants dans les entités actuelles. Les contraintes FK restent à ajouter.
