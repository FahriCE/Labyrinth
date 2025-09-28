# Instructions d'installation et d'exécution du projet "Labyrinthe" sur IntelliJ

Ceci est une tutoriel sur comment installer et exécuter sur Intellij mais si vous voulez savoir comment le faire sur le 
bash Linux, il faut glisser tout en bas.

## Prérequis
Avant de commencer, assurez-vous d'avoir installé les outils suivants :
- Java Development Kit (JDK) : Version 22 ou supérieure.
- IntelliJ IDEA : Version Communautaire ou Ultimate.
- Git : Pour cloner le dépôt si nécessaire.

## Installation
1. Cloner le dépôt : Si vous ne l'avez pas encore fait, clonez le dépôt à l'aide de la commande suivante :
```Git
git clone git@git.unistra.fr:vallee-cetinkaya/a31-labyrinthe.git
```

2. Ouvrir le projet dans IntelliJ :
- Lancez IntelliJ IDEA.
- Cliquez sur File > Open.
- Naviguez jusqu'au répertoire du projet, sélectionnez-le et cliquez sur OK.

3. Configurer le SDK Java :

   - Dans IntelliJ, accédez à File > Project Structure > Project. (Voir image 1 et 2)

![Affichage de TUTO_SDK_1.png](img/Tutos_INSTALL/TUTO_SDK_1.png)
![Affichage de TUTO_SDK_2.png](img/Tutos_INSTALL/TUTO_SDK_2.png)

- Sous "Project SDK", mettez la version openjdk-22 (voir image 3, flèche 1), si vous n'en avez pas alors cliquez sur "Download JDK" et 
sélectionnez la version 22 ou plus et le vendor openjdk (voir image 3 flèche 2).

![Affichage de TUTO_SDK_3.png](img/Tutos_INSTALL/TUTO_SDK_3.png)

## Compilation et exécution

1. Localiser le point d'entrée : 
   - Ouvrez le fichier Labyrinthe/src/Main.java. 


2. Exécuter le programme : 
   - Faites un clic droit sur le fichier Main.java dans l'arborescence des fichiers. 
   - Sélectionnez Run 'Main'.

![Affichage de TUTO_RUN_1.png](img/Tutos_INSTALL/TUTO_RUN_1.png)


3. Configurer une configuration d'exécution (facultatif) :
   - Accédez à Run > Edit Configurations....

![Affichage de TUTO_RUN_2.png](img/Tutos_INSTALL/TUTO_RUN_2.png)
   - Cliquez sur le bouton “+” et choisissez Application. 
   - Donnez un nom à la configuration (par ex., "Labyrinthe"). 
   - Spécifiez Main comme classe principale. 
   - Enregistrez les modifications et utilisez cette configuration pour exécuter le projet.

   ![Affichage de TUTO_RUN_3.png](img/Tutos_INSTALL/TUTO_RUN_3.png)
   
# Instructions d'installation et d'exécution du projet "Labyrinthe" sur bash Linux

- Avant de commencer, il faut vérifier la version que vous utilisez pour ça, il faut utiliser les commandes suivantes :
```bash
javac -version
java -version
```

Si vous êtes en version inférieur à openJDK 22 alors il faut télécharger puis extraire le fichier .tar.gz grâce à ce site : https://jdk.java.net/archive/

- Une fois, la version 22 installé, afin de faciliter le compilage et l'exécution, il faut d'abord créer un dossier bin afin de mettre tous
les fichiers .class là-dedans et utilisez la commande pour compiler.

```bash
mkdir -p ../bin
javac -d ../bin *.java */*.java */*/*.java
```

- Maintenant naviguez vers le répertoire bin puis, exécutez avec la commande suivante :

```bash
java Main
```