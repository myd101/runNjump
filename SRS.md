# Software Requirements Specification

## Run N' Jump

**Version:** 2.0  
**Updated:** December 8, 2026  
**Prepared by:** Mamadou Dia, Western Illinois University  
**Repository:** [https://github.com/myd101/runNjump](https://github.com/myd101/runNjump)

## 1. Introduction

### 1.1 Purpose

I wrote this SRS to describe the requirements and current behavior of my
single-player Java game, Run N' Jump. I cover the gameplay, controls, software
environment, build, and testing.

### 1.2 Scope

I developed Run N' Jump as a Java desktop game with three platforming levels.
I designed the player to jump across moving platforms, avoid enemies and sky
shots, and reach each level's exit. I added retro pixel graphics, a countdown
timer, character-color settings, and a final victory screen.

I kept the game offline. I did not include multiplayer, online services,
music, a score system, or background customization.

### 1.3 Intended audience

I prepared this document for players, developers, and my CS 491/CS 492 course
instructor. I explain the player experience first, followed by technical
details for building and testing my project.

### 1.4 Document conventions

- I identify requirements with IDs such as `FR-01` and `NFR-01`.
- I use “I expect” to describe behavior I require from the game.
- I document automated tests and manual gameplay checks in `TEST_CASES.md`.
- I put short run and build instructions in `README.txt`.

### 1.5 References

1. [My Run N' Jump GitHub repository](https://github.com/myd101/runNjump)
2. My Project Management Plan for runNjump, Version 2.0, November 2026.
3. WIU CS 491/CS 492 course project requirements.
4. Java 17, Java Swing/AWT, Maven, and JUnit 5 documentation.

## 2. Overall description

### 2.1 Product perspective

I built Run N' Jump as a standalone Java Swing application. When I launch it,
my application entry point opens the start menu. I designed the game to run
locally in a desktop window without an internet connection.

### 2.2 Product functions

I implemented:

- A start menu with Start, Settings, and Exit options.
- Three levels with moving platforms and a three-minute timer in each level.
- Keyboard controls for walking and jumping.
- Enemy waves in Levels 1 and 3, and sky-shot attacks in Levels 2 and 3.
- A settings screen where I can choose the player's color.
- A final victory screen with Play Again and Quit options.
- Retro pixel-art graphics.
- JUnit tests and a Maven build that creates a runnable JAR.

### 2.3 User classes

- **Player:** I designed the game so a player can use the menu, keyboard, and
  mouse without programming knowledge.
- **Developer or tester:** I maintain the Java source, Maven project, JUnit
  tests, and GitHub Actions build checks.

### 2.4 Operating environment

I target Windows, macOS, and Linux computers that have:

- Java 17 or newer to run my game.
- A JDK 17 or newer and Maven to build and test my source project.
- A graphical desktop, keyboard, and mouse.

I set the normal game window to 800 by 600 pixels. I do not support running
the game interface in a headless, command-line-only environment.

### 2.5 Design constraints and dependencies

- I wrote the application in Java using Swing/AWT and `Graphics2D`.
- I use Maven to manage the build and dependencies.
- I use NetBeans AbsoluteLayout for my menu/settings forms.
- I bundle runtime dependencies, including AbsoluteLayout, in my runnable JAR.
- I use JUnit Jupiter 5 for automated tests.
- I do not require network access while the game is running.

### 2.6 Assumptions

- I assume players have Java 17 or newer and a desktop display.
- I assume players have a standard keyboard.
- I require a JDK and Maven to build or test my source. Players do not need
  Maven just to run my packaged JAR.

## 3. Functional requirements

### 3.1 Start menu and settings

- **FR-01:** I expect my start menu to appear when I launch the game.
- **FR-02:** I can select Start to open Level 1.
- **FR-03:** I can select Settings to open the player-color screen.
- **FR-04:** I can choose Black, White, Red, Green, Yellow, Blue, Brown,
  Orange, Pink, Purple, or Gray.
- **FR-05:** When I confirm a valid color, my character uses it for the
  current application session. If I have not chosen a color, my character
  uses white.
- **FR-06:** I can select Exit from the start menu to close the application.

I keep the selected color in application memory. I do not save it after I
close and relaunch the application.

### 3.2 Player controls and movement

- **FR-07:** I can move left by holding **A** or the **Left Arrow** key.
- **FR-08:** I can move right by holding **D** or the **Right Arrow** key.
- **FR-09:** I can jump with **Space** while standing on the ground or a
  platform. Pressing Space while airborne does not start another jump.
- **FR-10:** I expect the game to detect when I land on the ground or a moving
  platform.
- **FR-11:** I keep the player inside the horizontal game-screen boundaries.
- **FR-12:** I can leave a level by pressing **Escape** or selecting the
  **Back to Menu** button.

### 3.3 Platforms and level progression

- **FR-13:** I use moving platforms that travel horizontally and vertically
  within each level.
- **FR-14:** When I reach the exit door in Level 1, my game opens Level 2.
- **FR-15:** When I reach the exit door in Level 2, my game opens Level 3.
- **FR-16:** When I reach the exit door in Level 3, my game stops gameplay and
  shows the victory screen.
- **FR-17:** I provide Play Again, which returns to the start menu, and Quit,
  which closes the application, on the victory screen.

### 3.4 Enemies and sky shots

- **FR-18:** In Levels 1 and 3, I show periodic waves of three enemies on three
  different moving platforms.
- **FR-19:** I vary enemy platforms and positions between waves. I adjust
  placement and appearance timing based on the player's position and
  movement. Enemies stay on their selected moving platforms while visible.
- **FR-20:** In Levels 2 and 3, I periodically fire sky shots from above the
  play area. I adjust their timing and aim based on the player's position and
  movement.
- **FR-21:** I fire two or three shots in a burst, depending on the current
  player-pressure value.
- **FR-22:** If the player touches an enemy or sky shot, I return the player
  to the ground and stop the fall. I continue the level instead of restarting
  it.

### 3.5 Timer

- **FR-23:** I start each level with a three-minute countdown shown on the
  game screen.
- **FR-24:** When the timer reaches zero, I return the player to the start
  menu.

### 3.6 Graphics

- **FR-25:** I use retro pixel art for the player, platforms, enemies,
  background, and exits.
- **FR-26:** I draw the player sprite as an 8-by-12-pixel figure scaled to
  32 by 48 screen pixels.
- **FR-27:** I show an animated victory screen with working Play Again and
  Quit buttons after the player completes Level 3.

## 4. External interface requirements

### 4.1 User interface

- I provide Start, Settings, and Exit on the start menu.
- I show a Back to Menu button and remaining time in each level.
- I provide a color list, preview/name field, and confirmation button in
  Settings.
- I show the victory message, Play Again, and Quit on the final screen.

### 4.2 Hardware interfaces

- I use the keyboard for movement, jumping, and Escape.
- I use the mouse for menu, settings, and victory-screen buttons.
- I display the game window and pixel-art graphics on the computer monitor.

### 4.3 Software interfaces

- I require Java 17 or newer.
- I use Java Swing/AWT and `Graphics2D`.
- I use Maven to build and test my project.
- I use NetBeans AbsoluteLayout and bundle it in the runnable JAR.
- I use JUnit Jupiter 5 for automated tests.

### 4.4 Communications interfaces

I do not connect my running game to a server or the internet. I do not collect
or transmit player information.

## 5. Non-functional requirements

- **NFR-01 Performance:** I target approximately 60 frames per second so
  movement and animation feel responsive.
- **NFR-02 Portability:** I package the game to run on Windows, macOS, and
  Linux systems with Java 17 or newer and a graphical desktop.
- **NFR-03 Usability:** I keep the controls and menu actions simple to learn.
- **NFR-04 Reliability:** I stop a level's timer when I leave that level, and
  I open the next level or victory screen without leaving the previous level
  running.
- **NFR-05 Privacy:** I do not collect or transmit personal information.
- **NFR-06 Visual safety:** I avoid high-frequency flashing effects.
- **NFR-07 Maintainability:** I keep my source code, tests, build
  configuration, and user instructions in Git.

## 6. Build, testing, and delivery

### 6.1 Build and run

I keep my Maven source project in the `runNjump` directory, beside `pom.xml`.

- I build and run my automated tests with `mvn clean verify`.
- My Maven build creates
  `target/runNjump-1.0-SNAPSHOT-jar-with-dependencies.jar`.
- I run the packaged game with
  `java -jar target/runNjump-1.0-SNAPSHOT-jar-with-dependencies.jar`.
- I bundle runtime dependencies in the JAR. Java is still required to run it.

### 6.2 Verification

- I use JUnit 5 for automated tests. I keep the test classes under
  `src/test/java/com/mycompany/rnj_startmenu/`.
- I document my 21 automated test cases and manual end-to-end checks in
  `TEST_CASES.md`.
- I configured GitHub Actions to run the Maven build and tests on Ubuntu,
  Windows, and macOS.
- My Swing tests need a graphical desktop. They may be skipped on headless
  test runners; the test output identifies tests that were run or skipped.

I also check gameplay manually by playing through all three levels, checking
enemy and sky-shot hits, allowing the timer to expire, using Escape, and
checking color behavior.

### 6.3 Project management alignment

I documented my project purpose, roles, iterative development approach,
resources, risks, and delivery process in my Project Management Plan (PMP),
Version 2.0. I worked on the project by myself and handled project management,
design, implementation, configuration management, and testing.

I use Git for version control, NetBeans for Java development, Maven for
builds, and GitHub Actions for cross-platform build checks. I added the Maven
assembly plugin so my final JAR includes AbsoluteLayout and runs without a
separate dependency folder.

## 7. Current scope and known limitations

- When an enemy or sky shot hits the player, I return the player to the ground
  instead of restarting the level.
- When a level timer expires, I return to the start menu instead of restarting
  the level.
- When the player presses Escape, I immediately return to the start menu; I do
  not show a separate menu/quit dialog.
- I do not save the selected player color after the application closes.
- My enemies ride their moving platforms; they do not patrol independently.
- I have not included background customization, music, multiplayer, or online
  features.
