**HOW TO RUN THE CODE - RUN THESE COMMANDS IN THE FOLLOWING ORDER:**

_Command 1_

To compile all the classes:

javac -d bin src/*.java 

_Command 2_

jar -cvf MyGame.jar -C bin/ . -C src/ images/ -C src/ csvFiles/

_Command 3_

jar -cvfm MyGame.jar manifest.txt -C bin/ . -C src/ images/ -C src/ csvFiles/

_Command 4_

java -jar MyGame.jar

Re-run each of the 4 commands every time you change something in the code and want to test it out.


**Pixel Pals**

The software is a virtual pet game that involves taking care of a pet and keeping it alive. It starts with a main menu with commands to start a new game, play an existing game, see a tutorial on how to play, set up parental controls, and exit the game.

The player takes care of the pet by clicking commands on-screen to fill a specific need, and the game ends when a pet dies. Its target audience is children and requires parent supervision. There is a password required to view or reset the playing stats, restrict playtime or revive a dead pet for the player to play with that formerly deceased pet again.

**HOW TO RUN JUNIT TESTS:**

**Note:** We chose not to place the JUnit test files in a separate `test` folder inside the `src` directory because doing so caused multiple errors. These errors were resolved when the test files were placed in the same folder as the main code, so we decided to keep this structure.

**Requirements:**
- Java 21+
- Maven installed 
- Using VS Code (with Test Runner Extension)

**To run tests in VSCode**
1. Open the workspace folder in VS Code
2. Make sure the test files are recognized (in `src/`), navigate from group52 to src
3. Click the **Testing** tab
4. Click `Run Test` next to any class or test method to run

Here’s how it looks when you run tests using the Test Runner extension:

![Test Runner in VS Code](src/images/test-runner-preview.png)
