# Run N' Jump JUnit Test Plan

## Team split

There are eight production classes in the project. Each member owns four classes and the case IDs below are unique to that member.

| Member | Classes owned | JUnit test files |
|---|---|---|
| Member 1 (you) | `NewJFrame`, `Level1`, `Level2`, `Level3` | `NewJFrameTest`, `Level1Test`, `Level2Test`, `Level3Test` |
| Member 2 (teammate) | `StartPanel`, `RetroPixelArt`, `RNJ_StartMenu`, `RunNjump` | `StartPanelTest`, `RetroPixelArtTest`, `RNJStartMenuTest`, `RunNjumpTest` |

`SwingTestSupport` is shared test infrastructure and is not one of the production classes being counted. Swing tests require a desktop environment; they are skipped in headless environments.

## Member 1 cases

| Case | Class | Type | Steps | Expected result |
|---|---|---|---|---|
| M1-01 | `NewJFrame` | Unit / white-box | Map every supported color name; also try blank and unknown names. | Each supported name maps to its specified `Color`; blank and unknown names return `null`. |
| M1-02 | `NewJFrame` | Integration | Select Blue, confirm, then open Settings again. | Blue is saved and is selected in the next Settings window. |
| M1-03 | `Level1` | Unit / white-box | Set left/right input and invoke one game update; move beyond the right edge. | Player moves by the configured speed and remains inside the game panel. |
| M1-04 | `Level1` | Unit / white-box | Send Space while grounded and while airborne. | Jump velocity is set only when grounded. |
| M1-04a | `Level1` | Unit / white-box | Fall onto the floor and then onto a moving platform. | The player lands, stops falling, and is marked grounded. |
| M1-05 | `Level1` | Unit / white-box | Spawn an enemy wave and inspect each platform and enemy rectangle. | Exactly three different platforms are used; each enemy remains within its platform. |
| M1-06 | `Level1` | Unit / white-box | Advance the visible-enemy timer to its configured duration. | The wave disappears and the next spawn delay is scheduled. |
| M1-06a | `Level1` | Integration | Reach the Level 1 door. | Level 2 opens. |
| M1-07 | `Level2` | Unit / white-box | Inspect initial timer and platform states. | Timer starts at 3 minutes and no platform enemy is active. |
| M1-07a | `Level2` | Unit / white-box | Advance one frame from 03:00, then 60 frames total, then cross the 00:01 boundary. | HUD shows 03:00 until a full second elapses, then 02:59 and 00:01 at the correct boundaries. |
| M1-08 | `Level2` | Unit / white-box | Fire a burst at low and high player pressure. | The low-pressure burst has two shots and the high-pressure burst has three. |
| M1-09 | `Level2` | Unit / white-box | Inspect a burst's projectile velocities. | Shots travel downward at the same speed as Level 1. |
| M1-09a | `Level2` | Integration | Reach the Level 2 door. | Level 3 opens. |
| M1-10 | `Level3` | Integration | Spawn a wave and fire a low-pressure burst. | Level 3 combines three platform enemies with two sky shots. |
| M1-11 | `Level3` | Integration | Move the player into the final portal and update the game. | Gameplay stops and the animated victory screen appears. |

## Member 2 cases

| Case | Class | Type | Steps | Expected result |
|---|---|---|---|---|
| M2-01 | `StartPanel` | Integration | Activate Start. | The menu closes and Level 1 opens. |
| M2-02 | `StartPanel` | Integration | Activate Settings. | The color settings window opens while the menu remains available. |
| M2-03 | `RetroPixelArt` | Unit / white-box | Render the player sprite to an in-memory image and measure its pixels. | The sprite occupies exactly 8 by 12 scaled pixels (32 by 48 at scale 4), with no drawing outside its bounds. |
| M2-04 | `RetroPixelArt` | Unit / white-box | Render the victory screen and inspect its action bounds. | The screen renders and Play Again / Quit buttons are separate and inside the panel. |
| M2-05 | `RNJ_StartMenu` | Integration | Run its `main` method. | A visible start menu opens with the title `Run N' Jump!`. |
| M2-06 | `RunNjump` | Integration | Run the configured application entry point. | The start menu appears. |

## Manual end-to-end cases

Run these from NetBeans with the game visible. Record actual results separately; do not mark a case passed until it has been run.

| Case | Steps | Expected result |
|---|---|---|
| IT-01 | Start a new game, reach Level 1's door, then Level 2's door, then Level 3's door. | Levels load in order and the final victory screen appears. |
| IT-02 | Contact an enemy in Levels 1 or 3, then get hit by a sky shot in Levels 2 or 3. | The behavior should match the agreed failure/restart requirement. |
| IT-03 | Let a level timer reach zero. | The behavior should match the agreed timeout/restart requirement. |
| IT-04 | Press Escape during gameplay. | The game should provide the menu/quit behavior described in the SRS. |
| IT-05 | Choose a character color, close and relaunch the entire application, then inspect Settings. | The chosen color should persist if persistence across launches is required. |

## SRS items to reconcile

The current SRS says enemies move, enemy contact and timeout restart the current level, Escape presents menu/quit options, and character style is saved. The current code instead keeps enemies fixed on moving platforms, sends the player back to the ground after enemy/projectile hits, returns to the menu on timeout, returns to the menu immediately on Escape, and stores color in static process memory. Confirm whether those behaviors should be changed or whether the SRS should be updated before treating IT-02 through IT-05 as passing requirements.

## Running the tests in NetBeans

Open the `runNjump` Maven project, let NetBeans resolve the JUnit 5 test dependency, then run **Test** on the project or on an individual test file. The Swing tests need a graphical desktop session; the pure rendering/color tests can run headlessly.
