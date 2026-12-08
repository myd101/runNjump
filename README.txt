RUN N' JUMP - README

Run N' Jump is a Java Swing game.

REQUIREMENTS
- Java 17 or newer to run the game.
- JDK 17 or newer and Maven 3.9 or newer to build and test it.
- A computer with a desktop environment to show the game window.

HOW TO PLAY

1. Select Start on the main menu.
2. Move left with A or the left arrow key. Move right with D or the right
   arrow key.
3. Press Space to jump. You can jump when standing on the ground or a platform.
4. Avoid enemies and sky shots. A hit sends you back to the ground.
5. Use the platforms to reach the open door and move to the next level. Reach
   the door in Level 3 to win.

Each level has a three-minute timer. If time runs out, the game returns to the
main menu. Press Escape or select Back to Menu to leave a level. After winning,
select Play Again to return to the menu or Quit to close the game.

RUN THE GAME

In NetBeans:
1. Open the runNjump folder as a Maven project.
2. Select Run Project.

To run the packaged game from the runNjump folder:

Windows:
java -jar target\runNjump-1.0-SNAPSHOT-jar-with-dependencies.jar

macOS or Linux:
java -jar target/runNjump-1.0-SNAPSHOT-jar-with-dependencies.jar

The runnable JAR includes the game's dependencies and images. Java is still
required, but Maven is not needed just to play the game.

BUILD AND TEST

Open a terminal in the runNjump folder and run:

mvn clean verify

This compiles the game, runs the JUnit tests, and creates the runnable JAR at:

target\runNjump-1.0-SNAPSHOT-jar-with-dependencies.jar

In NetBeans, use Clean and Build to build and test the project. See
TEST_CASES.md for the test cases and team-member test assignments.
