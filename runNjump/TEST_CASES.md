# Run N' Jump JUnit Test Cases

The project has eight production classes and 21 automated JUnit tests.
`SwingTestSupport` is shared test infrastructure and is not counted as a
production class. Swing tests require a desktop environment; they may be
skipped in headless environments.

## Automated JUnit cases

| Case | Class | Type | Steps | Expected result |
|---|---|---|---|---|
| TC-01 | `NewJFrame` | Unit / white-box | Map every supported color name; also try blank and unknown names. | Each supported name maps to its specified `Color`; blank and unknown names return `null`. |
| TC-02 | `NewJFrame` | Integration | Select Blue, confirm, then open Settings again. | Blue is selected in the next Settings window during the same application session. |
| TC-03 | `Level1` | Unit / white-box | Set left/right input and invoke one game update; move beyond the right edge. | Player moves by the configured speed and remains inside the game panel. |
| TC-04 | `Level1` | Unit / white-box | Send Space while grounded and while airborne. | Jump velocity is set only when grounded. |
| TC-05 | `Level1` | Unit / white-box | Fall onto the floor and then onto a moving platform. | The player lands, stops falling, and is marked grounded. |
| TC-06 | `Level1` | Unit / white-box | Spawn an enemy wave and inspect each platform and enemy rectangle. | Exactly three different platforms are used; each enemy remains within its platform. |
| TC-07 | `Level1` | Unit / white-box | Advance the visible-enemy timer to its configured duration. | The wave disappears and the next spawn delay is scheduled. |
| TC-08 | `Level1` | Integration | Reach the Level 1 door. | Level 2 opens. |
| TC-09 | `Level2` | Unit / white-box | Inspect initial timer and platform states. | Timer starts at 3 minutes and no platform enemy is active. |
| TC-10 | `Level2` | Unit / white-box | Advance one frame from 03:00, then 60 frames total, then cross the 00:01 boundary. | HUD shows 03:00 until a full second elapses, then 02:59 and 00:01 at the correct boundaries. |
| TC-11 | `Level2` | Unit / white-box | Fire a burst at low and high player pressure. | The low-pressure burst has two shots and the high-pressure burst has three. |
| TC-12 | `Level2` | Unit / white-box | Inspect a burst's projectile velocities. | Shots travel downward at the same speed as Level 1. |
| TC-13 | `Level2` | Integration | Reach the Level 2 door. | Level 3 opens. |
| TC-14 | `Level3` | Integration | Spawn a wave and fire a low-pressure burst. | Level 3 combines three platform enemies with two sky shots. |
| TC-15 | `Level3` | Integration | Move the player into the final portal and update the game. | Gameplay stops and the animated victory screen appears. |
| TC-16 | `StartPanel` | Integration | Activate Start. | The menu closes and Level 1 opens. |
| TC-17 | `StartPanel` | Integration | Activate Settings. | The color settings window opens while the menu remains available. |
| TC-18 | `RetroPixelArt` | Unit / white-box | Render the player sprite to an in-memory image and measure its pixels. | The sprite occupies exactly 8 by 12 scaled pixels (32 by 48 at scale 4), with no drawing outside its bounds. |
| TC-19 | `RetroPixelArt` | Unit / white-box | Render the victory screen and inspect its action bounds. | The screen renders and Play Again / Quit buttons are separate and inside the panel. |
| TC-20 | `RNJ_StartMenu` | Integration | Run its `main` method. | A visible start menu opens with the title `Run N' Jump!`. |
| TC-21 | `RunNjump` | Integration | Run the configured application entry point. | The start menu appears. |

## Manual end-to-end cases

Run these with the game visible. Record actual results separately; do not mark
a case passed until it has been run.

| Case | Steps | Expected result |
|---|---|---|
| IT-01 | Start a new game, reach Level 1's door, then Level 2's door, then Level 3's door. | Levels load in order and the final victory screen appears. |
| IT-02 | Contact an enemy in Levels 1 or 3, then get hit by a sky shot in Levels 2 or 3. | Each hit returns the player to the ground; the level continues. |
| IT-03 | Let a level timer reach zero. | The game returns to the start menu. |
| IT-04 | Press Escape during gameplay, then try the Back to Menu button. | Either action returns to the start menu. |
| IT-05 | Choose a character color, reopen Settings, then close and relaunch the application. | The color remains selected while the application is open; it resets after relaunch. |

These manual checks document the current implementation described in `SRS.md`.

## Running the tests in NetBeans

Open the `runNjump` Maven project, let NetBeans resolve the JUnit 5 test
dependency, then run **Test** on the project or on an individual test file.
Swing tests need a graphical desktop session; the pure rendering/color tests
can run headlessly.
