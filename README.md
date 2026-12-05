# AutoLock
## TP Vehicule : réponses aux questions

### Question 1 : pourquoi `VehiculeResponseDTO` contient l'id et le statut, alors que `VehiculeRequestDTO` ne les contient pas ?

Quand on ajoute un véhicule, l'id est créé tout seul par la base de données et le statut est mis à `DISPONIBLE` automatiquement. Donc le client n'a pas besoin de les envoyer. Par contre, dans la réponse on les montre pour que le client voie le véhicule créé en entier.

### Question 2 : pourquoi la conversion `toDto` doit-elle s'exécuter dans la méthode `@Transactional` du service et pas dans le contrôleur ?

Dans `toDto` on récupère l'agence et les équipements du véhicule. Ces données ne sont chargées que quand on en a besoin (lazy), et pour ça il faut que la transaction soit encore ouverte. C'est le cas dans le service. Dans le contrôleur elle est déjà fermée, donc on aurait une erreur `LazyInitializationException`.

### Question 3 : pourquoi place-t-on les contraintes de validation sur le DTO de requête plutôt que sur l'entité `Vehicule` ?

Le DTO de requête, c'est ce que le client envoie. Donc on vérifie les données tout de suite, avant d'aller dans le service, et on renvoie une erreur 400 avec un message clair. L'entité, elle, sert juste à la base de données, donc on évite de mélanger les deux.
