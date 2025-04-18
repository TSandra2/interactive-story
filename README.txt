1. Livre Dont Vous Êtes Le Héros

Ce projet est une application Java interactive inspirée du concept des "livres dont vous êtes le héros". Il permet à l’utilisateur de naviguer dans une aventure en utilisant une interface console.

=> Structure du projet

- src/ : Code source Java
- build/ : Fichiers compilés
- dist/ : Contient le fichier `app.jar` généré
- src/resources/ : Fichiers texte et autres ressources
- src/tests/ : Contient les classes de tests
- build.xml : Fichier de build Apache Ant

---

=> Exécution
Pour compiler et executer le projet il faut se placer a la racine de projet, le repertoire ou se situe build.xml.

1. Compiler le projet:
ant compile


2. Lancer le livre:
ant run
ou
ant run-book


3. Lancer la version graphique du graphe:
ant run-graphviewer

4. Lancer l'InfoBook (informations sur le livre):
ant run-infobook

=> Tests
1. Tous les tests : Pour executer tous les testes au meme temps
ant run-tests

2. Tests individuels
ant run-bfs-tests
ant run-dfs-tests
ant run-position-tests
ant run-bookgraph-tests
ant run-paragraphanalyzer-tests
ant run-paragraph-tests
ant run-textbook-tests
ant run-graphanalyzer-tests
ant run-graph-tests

=> Nettoyage
Pour nettoyer les fichiers compilés :
ant clean

=> Fichier app.jar
1. Comment cree le fichier:
ant jar

2. Comment utiliser le app.jar
java -cp dist/app.jar app.GraphViewer
java -cp dist/app.jar app.InfoBook
java -cp dist/app.jar app.MainSoulThief



=> Aide
ant help
