# Jeu de Devinette Numérique

## 📝 Objectif
L'objectif est de proposer un jeu interactif où l'utilisateur doit trouver un nombre mystère généré aléatoirement par l'ordinateur. 
Le joueur dispose d'un nombre limité de tentatives (10).
## 🎮 Principe du jeu
L'ordinateur choisit un nombre secret entre **1 et 100**.
Le joueur a pour mission de le trouver en **10 tentatives** maximum. 
À chaque essai, le programme fournit un indice :
* **"C'est plus !"** : Le nombre secret est plus grand.
* **"C'est moins !"** : Le nombre secret est plus petit.

## 🚀 Fonctionnalités Techniques
- **Génération Aléatoire** : Utilisation de la classe `java.util.Random` pour garantir une expérience différente à chaque partie.
- **Blindage de Saisie** : Implémentation de `scanner.hasNextInt()` pour empêcher le programme de planter si l'utilisateur saisit du texte au lieu d'un nombre.
- **Gestion des Tentatives** : Système de décompte intelligent qui ne pénalise pas le joueur en cas d'erreur de saisie (grâce à `essai--`).
- **Sortie de Boucle Optimisée** : Utilisation de l'instruction `break` pour arrêter le programme immédiatement après une victoire.

## 📋 Structure de l'Algorithme
Le programme suit une logique séquentielle :
1. **Phase d'Initialisation** : Instanciation du Scanner et du générateur de nombres.
2. **Corps de Boucle (`for`)** :
    - Lecture de la proposition.
    - Validation de la donnée.
    - Comparaison logique (si/sinon).
3. **Conclusion** : Affichage du message de succès ou révélation du nombre secret en cas d'échec.
