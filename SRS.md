# Software Requirements Specification

## Run N' Jump

**Version:** 2.0  
**Updated:** December 8, 2026  
**Prepared by:** Mamadou Dia, Western Illinois University  
**Repository:** [https://github.com/myd101/runNjump](https://github.com/myd101/runNjump)

## 1. Introduction

### 1.1 Purpose

This document describes the requirements for Run N' Jump, a single-player,
2D platform game. It records the implemented game behavior, user controls,
software environment, and ways to verify the project.

### 1.2 Scope

Run N' Jump is a Java desktop game with three platforming levels. The player
jumps across moving platforms, avoids enemies and sky shots, and reaches each
level's exit. The game uses retro pixel graphics, a countdown timer, a settings
screen for the player color, and a final victory screen.

The project is an offline game. It does not include multiplayer, online
services, music, a score system, or background customization.

### 1.3 Intended audience

This document is for the player, project developers, and the CS 491/CS 492
course instructor. The player sections explain how the game behaves; the
technical sections describe how it is built and tested.

### 1.4 Document conventions

- Requirements use IDs such as `FR-01` and `NFR-01`.
- “Shall” indicates a required behavior.
- `TEST_CASES.md` contains automated test cases and manual gameplay checks.
- `README.txt` contains short instructions for running and building the game.

### 1.5 References

1. [Run N' Jump GitHub repository](https://github.com/myd101/runNjump)
2. Project Management Plan for runNjump, Version 2.0, November 2026.
3. WIU CS 491/CS 492 course project requirements.
4. Java 17, Java Swing/AWT, Maven, and JUnit 5 documentation.

## 2. Overall description

### 2.1 Product perspective

Run N' Jump is a standalone Java Swing application. Its application entry
point opens a start menu, and the game runs locally in a desktop window.
Internet access is not needed to play.

### 2.2 Product functions

The application provides:

- A start menu with Start, Settings, and Exit options.
- Three levels with moving platforms and a three-minute timer in each level.
- Keyboard controls for walking and jumping.
- Enemy waves in Levels 1 and 3, and sky-shot attacks in Levels 2 and 3.
- A settings screen for choosing the player's color.
- A final victory screen with Play Again and Quit options.
- Retro pixel-art graphics.
- JUnit tests and a Maven build that creates a runnable JAR.

### 2.3 User classes

- **Player:** Uses the menu, keyboard, and mouse. No programming knowledge is
  required.
- **Developer or tester:** Uses the Java source, Maven project, JUnit tests,
  and GitHub Actions results to maintain and verify the game.

### 2.4 Operating environment

- Windows, macOS, or Linux with a graphical desktop.
- Java 17 or newer to run the game.
- JDK 17 or newer and Maven to build and test the source project.
- A keyboard for gameplay and a mouse for menu and victory-screen buttons.

The normal game window is 800 by 600 pixels. The game cannot display its
interface in a headless, command-line-only environment.

### 2.5 Design constraints and dependencies

- The application is written in Java and uses Swing/AWT and `Graphics2D`.
- Maven manages the build and dependencies.
- The project uses NetBeans AbsoluteLayout for its menu/settings forms.
- The runnable JAR bundles its runtime dependencies, including AbsoluteLayout.
- JUnit Jupiter 5 is used for automated tests.
- The game does not require network access while it is running.

### 2.6 Assumptions

- The player's computer has Java 17 or newer and a desktop display.
- The player has a standard keyboard.
- Maven and a JDK are available when building or testing from source. They are
  not needed just to run the packaged JAR.

## 3. Functional requirements

### 3.1 Start menu and settings

- **FR-01:** When launched, the application shall display the start menu.
- **FR-02:** Selecting Start shall open Level 1.
- **FR-03:** Selecting Settings shall open the player-color settings screen.
- **FR-04:** Settings shall offer the colors Black, White, Red, Green, Yellow,
  Blue, Brown, Orange, Pink, Purple, and Gray.
- **FR-05:** Confirming a valid color shall apply it to the player during the
  current application session. If no color is selected, the player shall use
  white.
- **FR-06:** Selecting Exit from the start menu shall close the application.

The selected color is kept in application memory. It is not saved across
closing and relaunching the application.

### 3.2 Player controls and movement

- **FR-07:** The player shall move left using **A** or the **Left Arrow** key.
- **FR-08:** The player shall move right using **D** or the **Right Arrow** key.
- **FR-09:** The player shall jump using **Space** when standing on the ground
  or a platform. Pressing Space while airborne shall not start another jump.
- **FR-10:** The player shall land on the ground and moving platforms through
  collision detection.
- **FR-11:** The player shall remain within the horizontal game-screen
  boundaries.
- **FR-12:** The player shall be able to leave a level using **Escape** or the
  **Back to Menu** button.

### 3.3 Platforms and level progression

- **FR-13:** Each level shall contain moving platforms that move horizontally
  and vertically within the play area.
- **FR-14:** Reaching the exit door in Level 1 shall open Level 2.
- **FR-15:** Reaching the exit door in Level 2 shall open Level 3.
- **FR-16:** Reaching the exit door in Level 3 shall stop gameplay and show the
  victory screen.
- **FR-17:** The victory screen shall offer Play Again, which returns to the
  start menu, and Quit, which closes the application.

### 3.4 Enemies and sky shots

- **FR-18:** Levels 1 and 3 shall periodically show waves of three enemies on
  three different moving platforms.
- **FR-19:** Enemy platforms and positions shall vary between waves. Their
  placement and appearance timing shall respond to the player's position and
  movement. Enemies remain on their selected moving platforms while visible.
- **FR-20:** Levels 2 and 3 shall periodically fire sky shots from above the
  play area. Their timing and aim shall respond to the player's position and
  movement.
- **FR-21:** A sky-shot attack shall contain two or three shots, depending on
  the current player-pressure value.
- **FR-22:** Contact with an enemy or sky shot shall return the player to the
  ground and stop the player's fall. The level continues; the level does not
  restart.

### 3.5 Timer

- **FR-23:** Each level shall start with a three-minute countdown shown on the
  game screen.
- **FR-24:** When the timer reaches zero, the game shall return to the start
  menu.

### 3.6 Graphics

- **FR-25:** The game shall use a retro pixel-art style for the player,
  platforms, enemies, background, and exits.
- **FR-26:** The player sprite shall be drawn as an 8-by-12-pixel figure scaled
  to 32 by 48 screen pixels.
- **FR-27:** The final victory screen shall be animated and provide working
  Play Again and Quit buttons.

## 4. External interface requirements

### 4.1 User interface

- The start menu provides Start, Settings, and Exit.
- Each level displays a Back to Menu button and the remaining time.
- Settings provides a color list, a preview/name field, and a confirmation
  button.
- The final screen displays the victory message, Play Again, and Quit.

### 4.2 Hardware interfaces

- Keyboard: movement, jump, and Escape controls.
- Mouse: menu, settings, and victory-screen buttons.
- Display: shows the game window and pixel-art graphics.

### 4.3 Software interfaces

- Java 17 or newer.
- Java Swing/AWT and `Graphics2D`.
- Maven for building and testing.
- NetBeans AbsoluteLayout, bundled in the runnable JAR.
- JUnit Jupiter 5 for automated tests.

### 4.4 Communications interfaces

The running game does not connect to a server or use the internet. It does not
collect or transmit player information.

## 5. Non-functional requirements

- **NFR-01 Performance:** The game loop shall target approximately 60 frames
  per second so that movement and animation are responsive.
- **NFR-02 Portability:** The packaged JAR shall run on Windows, macOS, and
  Linux systems with Java 17 or newer and a graphical desktop.
- **NFR-03 Usability:** Controls and menu actions shall be simple to learn.
- **NFR-04 Reliability:** The application shall stop level timers when leaving
  a level and shall open the next level or victory screen without leaving the
  previous level running.
- **NFR-05 Privacy:** The game shall not collect or transmit personal
  information.
- **NFR-06 Visual safety:** The game shall avoid high-frequency flashing
  effects.
- **NFR-07 Maintainability:** Source code, tests, build configuration, and
  user instructions shall be kept in the Git repository.

## 6. Build, testing, and delivery

### 6.1 Build and run

The source project is in the `runNjump` directory, beside `pom.xml`.

- Build and run the automated tests with `mvn clean verify`.
- Maven creates
  `target/runNjump-1.0-SNAPSHOT-jar-with-dependencies.jar`.
- Run the packaged game with
  `java -jar target/runNjump-1.0-SNAPSHOT-jar-with-dependencies.jar`.
- The packaged JAR includes runtime dependencies. Java is still required.

### 6.2 Verification

- Automated tests use JUnit 5. The test classes are under
  `src/test/java/com/mycompany/rnj_startmenu/`.
- The current suite has 21 automated test cases across eight production
  classes.
- `TEST_CASES.md` lists the test cases, the two-member class allocation, and
  manual end-to-end gameplay checks.
- GitHub Actions runs the Maven build and tests on Ubuntu, Windows, and macOS.
- Swing tests need a graphical desktop. They may be skipped on headless test
  runners; the test output identifies tests that were run or skipped.

Manual end-to-end checks include playing through all three levels, checking
enemy and sky-shot hits, allowing the timer to expire, using Escape, and
checking color behavior.

### 6.3 Project management alignment

The Project Management Plan (PMP), Version 2.0, describes the project purpose,
roles, iterative development approach, resources, risks, and delivery process.
The PMP identifies Mamadou Dia as the primary project developer. The course
testing allocation is recorded separately in `TEST_CASES.md`, which divides
the production-class tests between two members.

The project uses Git for version control, NetBeans for Java development, Maven
for builds, and GitHub Actions for cross-platform build checks. The Maven
assembly plugin was added so the final JAR includes AbsoluteLayout and can run
without a separate dependency folder.

## 7. Current scope and known limitations

- Enemy contact and sky-shot hits return the player to the ground instead of
  restarting the level.
- A level timeout returns to the start menu instead of restarting the level.
- Escape immediately returns to the start menu; it does not display a
  separate menu/quit dialog.
- The selected player color is not saved after the application is closed.
- Enemies ride their moving platforms; they do not patrol independently.
- Background customization, music, multiplayer, and online features are not
  included.
