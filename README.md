# Tetris Game - COMP2042 Coursework 2025

A modern implementation of the classic Tetris game built with JavaFX, inspired by the 1989 Tengen Tetris, featuring smooth animations, sound effects, and a polished user interface.

## GitHub

Repository: [https://github.com/DhirenGitHub/CW2025](https://github.com/DhirenGitHub/CW2025)

<<<<<<< HEAD
## Compilation Instructions
=======
- [Features](#features)
- [Screenshots](#screenshots)
- [Getting Started](#getting-started)
  - [Prerequisites](#prerequisites)
  - [Installation](#installation)
  - [Running the Game](#running-the-game)
- [How to Play](#how-to-play)
- [Project Structure](#project-structure)
- [Architecture](#architecture)
- [Testing](#testing)
- [Documentation](#documentation)
- [Build and Deployment](#build-and-deployment)
- [Technologies Used](#technologies-used)
- [Contributing](#contributing)
- [License](#license)

## Features

### Gameplay
- **Classic Tetris Mechanics** - All 7 standard Tetromino pieces (I, O, T, S, Z, J, L)
- **Smooth Animations** - Polished animations for piece movement and row clearing
- **Ghost Piece** - Preview where your piece will land
- **Hard Drop** - Instantly drop pieces to the bottom
- **Soft Drop** - Accelerated downward movement
- **Level Progression** - Increasing difficulty as you clear more lines
- **Score System** - Points for line clears with bonuses for multiple lines
- **Next Piece Preview** - See upcoming Tetromino

### Audio
- **Background Music** - Immersive gameplay soundtrack
- **Sound Effects** - Audio feedback for actions and events
- **Audio Manager** - Smooth playback and volume control

### User Interface
- **Modern Design** - Clean and intuitive interface
- **Responsive Controls** - Smooth keyboard input handling
- **Visual Feedback** - Clear indication of game state
- **Custom Styling** - Polished visual theme

## Screenshots
<img width="792" height="594" alt="image" src="https://github.com/user-attachments/assets/c3859865-db22-464f-967a-8e80e86576de" />
<img width="793" height="593" alt="image" src="https://github.com/user-attachments/assets/3489d1e8-a2d6-4daa-98a6-a2ccc4d88785" />
<img width="793" height="595" alt="image" src="https://github.com/user-attachments/assets/23663551-4919-46e1-a60b-2557e4d714bf" />



## Getting Started
>>>>>>> e4ab394b139f0be396cfdd77e4f254f53809c2e7

### Prerequisites

1. **Java Development Kit (JDK) 21 or higher**
   - Download from [Oracle](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://openjdk.org/)
   - Verify installation: `java -version`

2. **Apache Maven 3.9+**
   - Download from [Maven Official Site](https://maven.apache.org/download.cgi)
   - Verify installation: `mvn -version`

3. **JavaFX 21.0.6** (automatically managed by Maven)

### Step-by-Step Compilation

1. **Clone the repository**
   ```bash
   git clone https://github.com/DhirenGitHub/CW2025.git
   cd CW2025
   ```

2. **Clean and install dependencies**
   ```bash
   mvn clean install
   ```

3. **Compile the project**
   ```bash
   mvn compile
   ```

4. **Run the application**
   ```bash
   mvn javafx:run
   ```

### Alternative: Run from JAR

```bash
mvn clean package
java -jar target/CW2025-1.0-SNAPSHOT.jar
```

### Running Tests

```bash
mvn test
```

### Generating JavaDoc

```bash
mvn javadoc:javadoc
```
Open `javadocs/index.html` in a web browser to view documentation.

## Implemented and Working Properly

### Core Game Mechanics
- **Classic Tetris Gameplay**: All 7 standard Tetromino pieces (I, O, T, S, Z, J, L) with proper rotation mechanics
- **Collision Detection**: Accurate collision detection using matrix operations for piece-board and piece-piece interactions
- **Row Clearing**: Automatic detection and clearing of completed rows with proper score calculation
- **Ghost Piece**: Preview shadow showing where the current piece will land
- **Hard Drop**: Instant piece placement with space bar (30 point bonus)
- **Soft Drop**: Accelerated downward movement with down arrow
- **Piece Rotation**: Clockwise rotation with wall-kick system to prevent invalid rotations

### Scoring System
- **Quadratic Scoring Formula**: `50 × lines²` rewarding multi-line clears
  - Single: 50 points
  - Double: 200 points
  - Triple: 450 points
  - Tetris (4 lines): 800 points
- **Hard Drop Bonus**: 30 points per piece for instant placement
- **High Score Tracking**: Persistent storage of highest score achieved

### Level Progression
- **Automatic Level Advancement**: Every 10 lines cleared advances to next level
- **Dynamic Speed Increase**: `speed = max(100, 400 - (level - 1) × 30)` milliseconds
- **Speed Cap**: Minimum speed of 100ms prevents game from becoming unplayable

### Two-Player Mode
- **Competitive Multiplayer**: Side-by-side boards with independent game states
- **Separate Controls**: Player 1 (WASD + F) and Player 2 (Arrow Keys + Space)
- **Victory Conditions**: First player to reach game over loses
- **Individual Statistics**: Separate score, level, and lines tracking

### Audio System
- **Background Music**: Looping main menu and gameplay music
- **Sound Effects**: Audio feedback for piece placement, row clearing, hard drops, and game over
- **AudioManager**: Centralized audio control with proper resource management
- **Volume Control**: Adjustable volume levels (50% default for background music)

### User Interface
- **Animated Start Menu**: Falling Tetris pieces in background with parallax depth effect
- **Game Panels**: Professional UI with GameOverPanel, PausePanel, VictoryPanel, ControlsPanel
- **Visual Styling**: Custom CSS with arcade-style buttons (ipad-dark-grey class) and retro aesthetics
- **Next Piece Preview**: Display of upcoming Tetromino
- **Statistics Display**: Real-time score, level, and lines cleared counters
- **Pause Functionality**: Freeze game state with semi-transparent overlay

### Event System
- **Event-Driven Architecture**: Observer pattern implementation for game events
- **KeyInputHandler**: Centralized keyboard input processing
- **Event Types**: Move, Rotate, Drop, ClearRow events with proper propagation
- **Input Throttling**: Prevents excessive input during animations

### Resource Management
- **Organized Asset Structure**: Images stored in `/resources/images/`, audio in `/resources/audio/`
- **High Score Persistence**: Stored in `/resources/highscore.txt` with fallback to user directory
- **Custom Fonts**: ArcadeClassic font loaded from resources for retro aesthetic
- **Background Images**: Tetris logo and gameplay backgrounds properly loaded

### Testing
- **Comprehensive JUnit 5 Test Suite**: 149 tests across all major components
- **Test Coverage**:
  - `MatrixOperationsTest` (19 tests): Matrix operations, collision detection
  - `SimpleBoardTest` (21 tests): Game board logic, piece movement
  - `BrickRotatorTest` (18 tests): Rotation mechanics, wall kicks
  - `ScoreTest` (23 tests): Scoring system, level progression
  - `BrickColorManagerTest` (17 tests): Color management
  - `RandomBrickGeneratorTest` (15 tests): Brick generation distribution
  - `GameSpeedCalculatorTest` (13 tests): Speed calculations
  - `ClearRowTest` (23 tests): Row clearing logic, scoring bonuses
- **100% Pass Rate**: All 149 tests passing successfully
- **Maven Surefire Integration**: Automated test execution with `mvn test`

### Documentation
- **Complete JavaDoc**: Generated documentation for all 64+ classes
- **UML Class Diagram**: Comprehensive Mermaid diagram covering 40+ important classes
- **Inline Comments**: Clear explanations of complex logic throughout codebase

## Implemented but Not Working Properly

No features are currently in a non-working state. All implemented features have been tested and verified to work correctly through:
- Manual gameplay testing across multiple sessions
- Comprehensive JUnit test suite (149 tests, 100% pass rate)
- Edge case validation (boundary conditions, collision scenarios, scoring edge cases)

## Features Not Implemented

### Planned but Not Included

1. **Rotation Systems**
   - **Super Rotation System (SRS)**: Industry-standard rotation with advanced wall kicks
   - **Reason**: Time constraints; current rotation system with basic wall kicks is functional and sufficient for gameplay

2. **Hold Piece Feature**
   - **Description**: Ability to store current piece for later use (standard in modern Tetris)
   - **Reason**: Would require significant UI changes and game logic restructuring; prioritized core mechanics first

3. **T-Spin Detection**
   - **Description**: Bonus points for advanced T-piece placement techniques
   - **Reason**: Complex to implement correctly; requires rotation point system and specific board state checks

4. **Combo System**
   - **Description**: Consecutive line clears award additional points
   - **Reason**: Would require tracking clear history and implementing decay mechanics

5. **Online Multiplayer**
   - **Description**: Network-based multiplayer with remote opponents
   - **Reason**: Beyond scope; requires server infrastructure, networking code, and latency handling

6. **Replay System**
   - **Description**: Record and playback game sessions
   - **Reason**: Time constraints; would need input recording, serialization, and playback engine

7. **Customizable Controls**
   - **Description**: Allow users to remap keyboard controls
   - **Reason**: Fixed controls are sufficient for coursework requirements; customization adds UI complexity

8. **Save/Load Game State**
   - **Description**: Ability to save mid-game and resume later
   - **Reason**: Not required for core gameplay; serialization would add complexity

## New Java Classes

### com.comp2042.audio
1. **AudioManager.java** (`src/main/java/com/comp2042/audio/AudioManager.java`)
   - Singleton pattern implementation for centralized audio management
   - Handles background music and sound effects playback
   - Methods: `playSound()`, `playBackgroundMusic()`, `stopBackgroundMusic()`, `setVolume()`
   - Uses JavaFX MediaPlayer for audio playback

### com.comp2042.game.events
2. **ClearRow.java** (`src/main/java/com/comp2042/game/events/ClearRow.java`)
   - Event class representing row clearing with associated score
   - Stores number of rows cleared and calculated score bonus
   - Methods: `getRowsCleared()`, `getScoreBonus()`

3. **DownData.java** (`src/main/java/com/comp2042/game/events/DownData.java`)
   - Data class for downward movement events
   - Contains movement speed and distance information

4. **EventSource.java** (`src/main/java/com/comp2042/game/events/EventSource.java`)
   - Central event dispatcher following Observer pattern
   - Manages event listeners and event propagation
   - Methods: `addListener()`, `removeListener()`, `fireEvent()`

5. **EventType.java** (`src/main/java/com/comp2042/game/events/EventType.java`)
   - Enum defining all game event types: MOVE, ROTATE, DROP, CLEAR, GAME_OVER

6. **InputEventListener.java** (`src/main/java/com/comp2042/game/events/InputEventListener.java`)
   - Functional interface for handling input events
   - Used throughout event system for decoupled event handling

7. **KeyInputHandler.java** (`src/main/java/com/comp2042/game/events/KeyInputHandler.java`)
   - Centralized keyboard input processor
   - Translates JavaFX KeyEvents into game events
   - Handles input throttling to prevent spam

8. **MoveEvent.java** (`src/main/java/com/comp2042/game/events/MoveEvent.java`)
   - Event class for piece movement (left, right, down)
   - Contains direction and distance information

### com.comp2042.game.models
9. **Board.java** (`src/main/java/com/comp2042/game/models/Board.java`)
   - Interface defining core board operations
   - Methods: `movePiece()`, `rotatePiece()`, `checkCollision()`, `clearRows()`

10. **PlayerGameState.java** (`src/main/java/com/comp2042/game/models/PlayerGameState.java`)
    - Encapsulates complete game state for a single player
    - Contains board, score, level, current piece, next piece
    - Used for two-player mode to maintain separate states

11. **Score.java** (`src/main/java/com/comp2042/game/models/Score.java`)
    - Score tracking with JavaFX observable properties
    - Methods: `addScore()`, `getLevel()`, `getLinesCleared()`, `reset()`
    - Uses IntegerProperty for UI binding

12. **SimpleBoard.java** (`src/main/java/com/comp2042/game/models/SimpleBoard.java`)
    - Core implementation of Board interface
    - 10×20 grid with 2 hidden spawn rows
    - Handles all game logic: movement, rotation, collision, row clearing
    - Ghost piece calculation for visual preview

13. **ViewData.java** (`src/main/java/com/comp2042/game/models/ViewData.java`)
    - Data transfer object for rendering information
    - Contains board state, current piece, ghost piece position

### com.comp2042.logic.bricks
14. **Brick.java** (`src/main/java/com/comp2042/logic/bricks/Brick.java`)
    - Interface for all Tetromino pieces
    - Methods: `getShapes()`, `getColor()`, `getType()`

15. **BrickGenerator.java** (`src/main/java/com/comp2042/logic/bricks/BrickGenerator.java`)
    - Interface for brick generation strategies
    - Method: `generateBrick()`

16. **RandomBrickGenerator.java** (`src/main/java/com/comp2042/logic/bricks/RandomBrickGenerator.java`)
    - Implementation of BrickGenerator using Random
    - Ensures equal probability distribution across all 7 piece types
    - Factory pattern implementation

17. **IBrick.java** (`src/main/java/com/comp2042/logic/bricks/IBrick.java`)
    - I-piece (straight line) implementation
    - 4×4 rotation matrices for all 4 orientations
    - Color: Cyan

18. **OBrick.java** (`src/main/java/com/comp2042/logic/bricks/OBrick.java`)
    - O-piece (square) implementation
    - Single rotation state (symmetrical)
    - Color: Yellow

19. **TBrick.java** (`src/main/java/com/comp2042/logic/bricks/TBrick.java`)
    - T-piece implementation with 4 rotation states
    - Color: Purple

20. **SBrick.java** (`src/main/java/com/comp2042/logic/bricks/SBrick.java`)
    - S-piece (Z-rotated) implementation
    - Color: Green

21. **ZBrick.java** (`src/main/java/com/comp2042/logic/bricks/ZBrick.java`)
    - Z-piece implementation
    - Color: Red

22. **JBrick.java** (`src/main/java/com/comp2042/logic/bricks/JBrick.java`)
    - J-piece implementation
    - Color: Blue

23. **LBrick.java** (`src/main/java/com/comp2042/logic/bricks/LBrick.java`)
    - L-piece implementation
    - Color: Orange

### com.comp2042.ui.controllers
24. **GameController.java** (`src/main/java/com/comp2042/ui/controllers/GameController.java`)
    - Core game loop controller using JavaFX Timeline
    - Manages game state transitions (playing, paused, game over)
    - Handles automatic piece dropping at calculated intervals
    - Methods: `startGame()`, `pauseGame()`, `resumeGame()`, `gameOver()`

25. **GuiController.java** (`src/main/java/com/comp2042/ui/controllers/GuiController.java`)
    - Main single-player UI controller
    - FXML controller for gameLayout.fxml
    - Coordinates between game logic and UI rendering
    - Manages panel transitions (menu, game, pause, game over)

26. **TwoPlayerGuiController.java** (`src/main/java/com/comp2042/ui/controllers/TwoPlayerGuiController.java`)
    - Two-player mode UI controller
    - FXML controller for twoPlayerLayout.fxml
    - Manages two independent PlayerGameState instances
    - Handles victory conditions and player-specific events

### com.comp2042.ui.panels
27. **ControlsPanel.java** (`src/main/java/com/comp2042/ui/panels/ControlsPanel.java`)
    - Displays keyboard controls and game instructions
    - Shows control scheme for single and two-player modes
    - Styled with arcade aesthetic

28. **GameOverPanel.java** (`src/main/java/com/comp2042/ui/panels/GameOverPanel.java`)
    - Game over screen with final score display
    - "New High Score" notification when applicable
    - Buttons: "Main Menu", "New Game"

29. **NotificationPanel.java** (`src/main/java/com/comp2042/ui/panels/NotificationPanel.java`)
    - Displays temporary on-screen notifications
    - Used for multi-line clear bonuses (e.g., "DOUBLE!", "TETRIS!")
    - Fade-in/fade-out animations

30. **PausePanel.java** (`src/main/java/com/comp2042/ui/panels/PausePanel.java`)
    - Pause overlay with semi-transparent background
    - Options: "Resume", "Main Menu"
    - Displays current score during pause

31. **StartMenuPanel.java** (`src/main/java/com/comp2042/ui/panels/StartMenuPanel.java`)
    - Animated main menu with falling Tetris pieces
    - Parallax depth effect using Gaussian blur
    - Background music playback
    - Buttons: "1 PLAYER", "2 PLAYER", "CONTROLS", "QUIT"
    - Methods: `stopAnimation()`, `resumeAnimation()`, `stopMusic()`

32. **VictoryPanel.java** (`src/main/java/com/comp2042/ui/panels/VictoryPanel.java`)
    - Victory screen for two-player mode
    - Displays winning player and final statistics
    - Options: "Main Menu", "New Game"

### com.comp2042.ui.renderers
33. **GameRenderer.java** (`src/main/java/com/comp2042/ui/renderers/GameRenderer.java`)
    - Renders single-player game board to JavaFX Canvas
    - Draws grid, placed blocks, current piece, ghost piece
    - Uses BrickColorManager for consistent coloring
    - Method: `render(ViewData data)`

34. **TwoPlayerRenderer.java** (`src/main/java/com/comp2042/ui/renderers/TwoPlayerRenderer.java`)
    - Renders two side-by-side game boards
    - Coordinates rendering for both players
    - Uses GameConstants for proper positioning

### com.comp2042.utils
35. **BrickColorManager.java** (`src/main/java/com/comp2042/utils/BrickColorManager.java`)
    - Centralized color management for all Tetrominos
    - Methods: `getColor(int type)`, `getBorderColor(int type)`, `getShadowColor(int type)`
    - Creates darker/lighter variants for borders and shadows

36. **BrickRotator.java** (`src/main/java/com/comp2042/utils/BrickRotator.java`)
    - Handles piece rotation logic with wall-kick system
    - Manages rotation state (0-3 for 4 orientations)
    - Methods: `getNextShape()`, `getPreviousShape()`, `setCurrentShape()`
    - Returns NextShapeInfo objects

37. **FontLoader.java** (`src/main/java/com/comp2042/utils/FontLoader.java`)
    - Utility for loading custom fonts from resources
    - Loads ArcadeClassic font for retro aesthetic
    - Handles font loading errors gracefully

38. **GameConstants.java** (`src/main/java/com/comp2042/utils/GameConstants.java`)
    - Central location for all game constants
    - UI dimensions: BRICK_SIZE (20px), BRICK_GAP (1px), HIDDEN_ROWS (2)
    - Board positions: GAME_BASE_X/Y, PLAYER1_BASE_X/Y, PLAYER2_BASE_X/Y
    - File paths: HIGH_SCORE_FILE
    - Tetromino definitions: TETROMINOES (7 shapes), TETROMINO_COLORS

39. **GameSpeedCalculator.java** (`src/main/java/com/comp2042/utils/GameSpeedCalculator.java`)
    - Calculates game speed based on current level
    - Formula: `speed = max(100, 400 - (level - 1) × 30)` milliseconds
    - Method: `calculateSpeed(int level)`
    - Utility class with private constructor

40. **HighScoreManager.java** (`src/main/java/com/comp2042/utils/HighScoreManager.java`)
    - Manages persistent high score storage
    - Reads/writes to `/resources/highscore.txt`
    - Falls back to user directory (`~/.tetris/highscore.txt`) if resource not writable
    - Methods: `getHighScore()`, `setHighScore()`, `ensureFileExists()`

41. **MatrixOperations.java** (`src/main/java/com/comp2042/utils/MatrixOperations.java`)
    - Utility class for 2D array operations
    - Methods: `isOverlapping()`, `canPlaceBrick()`, `placeBrick()`, `removeBrick()`
    - Critical for collision detection and board state management

42. **MenuManager.java** (`src/main/java/com/comp2042/utils/MenuManager.java`)
    - Manages scene transitions between menu and gameplay
    - Handles cleanup when switching scenes
    - Methods: `showMenu()`, `showGame()`, `showTwoPlayerGame()`

43. **NextShapeInfo.java** (`src/main/java/com/comp2042/utils/NextShapeInfo.java`)
    - Data class holding rotation information
    - Contains shape matrix and rotation position
    - Used by BrickRotator for rotation calculations

### Test Classes (src/test/java)
44. **BrickColorManagerTest.java** - Tests color management (17 tests)
45. **GameSpeedCalculatorTest.java** - Tests speed calculations (13 tests)
46. **ClearRowTest.java** (game.events) - Tests row clearing events (9 tests)
47. **MatrixOperationsTest.java** - Tests matrix utilities (19 tests)
48. **SimpleBoardTest.java** - Tests board logic (21 tests)
49. **BrickRotatorTest.java** - Tests rotation mechanics (18 tests)
50. **RandomBrickGeneratorTest.java** - Tests brick generation (15 tests)
51. **ClearRowTest.java** (logic.workflow) - Tests workflow row clearing (14 tests)
52. **ScoreTest.java** - Tests scoring system (23 tests)

## Modified Java Classes

### Core Game Logic Modifications

1. **SimpleBoard.java** (`src/main/java/com/comp2042/game/models/SimpleBoard.java`)
   - **Commit**: 134c351 "Improved game dynamics"
   - **Changes**:
     - Enhanced collision detection for more accurate piece placement
     - Improved hard drop mechanics with proper animation timing
     - Fixed ghost piece calculation to handle edge cases near walls
   - **Rationale**: Original collision detection had edge cases where pieces could clip through blocks during rapid input

2. **SimpleBoard.java** (Earlier modification)
   - **Commit**: f218fc0 "Refined and added gameplay details"
   - **Changes**:
     - Added ghost piece preview functionality
     - Implemented soft drop with accelerated speed
     - Enhanced row clearing animation timing
   - **Rationale**: Needed visual feedback for piece placement and smoother gameplay feel

3. **ClearRow.java** (`src/main/java/com/comp2042/game/events/ClearRow.java`)
   - **Commit**: f218fc0 "Refined and added gameplay details"
   - **Changes**:
     - Added score bonus calculation based on number of rows cleared
     - Implemented quadratic scoring formula (50 × lines²)
   - **Rationale**: Standard Tetris scoring rewards multi-line clears exponentially

### UI Controller Modifications

4. **GuiController.java** (`src/main/java/com/comp2042/ui/controllers/GuiController.java`)
   - **Commit**: 134c351 "Improved game dynamics"
   - **Changes**:
     - Refined game loop timing for smoother animations
     - Improved pause/resume functionality
     - Enhanced event handling for piece placement
   - **Rationale**: Game loop had occasional stutter during row clearing animations

5. **GuiController.java** (Earlier modification)
   - **Commit**: b748bcf "Changed home menu and audio effects"
   - **Changes**:
     - Integrated AudioManager for sound effects
     - Added audio feedback for piece placement and row clearing
     - Connected hard drop sound effect
   - **Rationale**: Audio feedback significantly improves gameplay experience

6. **GuiController.java** (Earlier modification)
   - **Commit**: 760cd9e "Removed delay in new game button"
   - **Changes**:
     - Eliminated artificial delay when starting new game
     - Improved button responsiveness in game over state
   - **Rationale**: Delay frustrated players waiting to restart; instant response is better UX

7. **TwoPlayerGuiController.java** (`src/main/java/com/comp2042/ui/controllers/TwoPlayerGuiController.java`)
   - **Commit**: 134c351 "Improved game dynamics"
   - **Changes**:
     - Synchronized game loops for both players
     - Improved victory condition checking
     - Enhanced player-specific event handling
   - **Rationale**: Two-player mode had occasional desynchronization issues

8. **TwoPlayerGuiController.java** (Earlier modifications)
   - **Commit**: f218fc0 "Refined and added gameplay details"
   - **Changes**:
     - Added simultaneous game state updates
     - Implemented fair victory conditions
     - Enhanced rendering coordination
   - **Rationale**: Needed to ensure both players have identical timing and fair gameplay

9. **GameController.java** (`src/main/java/com/comp2042/ui/controllers/GameController.java`)
   - **Commit**: f218fc0 "Refined and added gameplay details"
   - **Changes**:
     - Refined Timeline-based game loop for consistent frame timing
     - Improved pause state handling
     - Enhanced transition between game states
   - **Rationale**: Game loop needed more precise timing control for level speed increases

10. **GameController.java** (Earlier modification)
    - **Commit**: 760cd9e "Removed delay in new game button"
    - **Changes**:
      - Removed 500ms artificial delay in game initialization
      - Improved state transition speed
    - **Rationale**: Delay served no purpose and slowed down user experience

### UI Panel Modifications

11. **StartMenuPanel.java** (`src/main/java/com/comp2042/ui/panels/StartMenuPanel.java`)
    - **Commit**: cb92033 "Class diagram and changed folder struct for resources"
    - **Changes**:
      - Updated resource paths for images from `/background.png` to `/images/background.png`
      - Updated logo path from `/tetris_logo.png` to `/images/tetris_logo.png`
    - **Rationale**: Resource reorganization for better project structure

12. **StartMenuPanel.java** (Earlier modification)
    - **Commit**: b748bcf "Changed home menu and audio effects"
    - **Changes**:
      - Completely redesigned main menu with animated falling pieces
      - Implemented parallax depth effect with Gaussian blur
      - Added background music playback with looping
      - Created grid-based scatter pattern to reduce piece overlapping
      - Enhanced visual styling with retro aesthetic
    - **Rationale**: Original menu was static and uninspiring; animated background creates engaging first impression

13. **StartMenuPanel.java** (Earlier modification)
    - **Commit**: 4b55a16 "Improved design elements throughout game"
    - **Changes**:
      - Added custom ArcadeClassic font loading
      - Improved button styling with ipad-dark-grey CSS class
      - Enhanced layout positioning
    - **Rationale**: Visual consistency and retro arcade aesthetic

14. **GameOverPanel.java** (`src/main/java/com/comp2042/ui/panels/GameOverPanel.java`)
    - **Commit**: b748bcf "Changed home menu and audio effects"
    - **Changes**:
      - Enhanced visual styling with arcade fonts
      - Added high score notification
      - Improved button layout and spacing
    - **Rationale**: Needed clearer visual hierarchy and better feedback on performance

15. **PausePanel.java** (`src/main/java/com/comp2042/ui/panels/PausePanel.java`)
    - **Commit**: b748bcf "Changed home menu and audio effects"
    - **Changes**:
      - Added semi-transparent overlay (75% opacity)
      - Enhanced text styling with arcade font
      - Improved button positioning
    - **Rationale**: Pause state needed clearer visual distinction from gameplay

16. **VictoryPanel.java** (`src/main/java/com/comp2042/ui/panels/VictoryPanel.java`)
    - **Commit**: b748bcf "Changed home menu and audio effects"
    - **Changes**:
      - Enhanced victory message styling with gold color
      - Improved player statistics display
      - Added arcade font consistency
    - **Rationale**: Victory screen needed more celebratory feel and clearer winner indication

17. **ControlsPanel.java** (`src/main/java/com/comp2042/ui/panels/ControlsPanel.java`)
    - **Commit**: 4b55a16 "Improved design elements throughout game"
    - **Changes**:
      - Redesigned control instruction layout
      - Added visual key indicators
      - Improved readability with better spacing
    - **Rationale**: Original controls panel was difficult to read; needed clearer visual hierarchy

### Rendering Modifications

18. **GameRenderer.java** (`src/main/java/com/comp2042/ui/renderers/GameRenderer.java`)
    - **Commit**: f218fc0 "Refined and added gameplay details"
    - **Changes**:
      - Enhanced block rendering with borders and shadows
      - Improved ghost piece transparency (0.3 opacity)
      - Added grid line rendering for better visual clarity
    - **Rationale**: Needed better visual distinction between placed blocks, current piece, and ghost piece

19. **GameRenderer.java** (Earlier modification)
    - **Commit**: 4b55a16 "Improved design elements throughout game"
    - **Changes**:
      - Updated color scheme to match arcade aesthetic
      - Enhanced border styling
      - Improved canvas clearing for smoother animations
    - **Rationale**: Visual consistency with overall retro theme

20. **TwoPlayerRenderer.java** (`src/main/java/com/comp2042/ui/renderers/TwoPlayerRenderer.java`)
    - **Commit**: f218fc0 "Refined and added gameplay details"
    - **Changes**:
      - Coordinated rendering for both player boards
      - Enhanced visual separation between boards
      - Improved rendering performance
    - **Rationale**: Two-player mode needed synchronized rendering and clear visual boundaries

### Audio Modifications

21. **AudioManager.java** (`src/main/java/com/comp2042/audio/AudioManager.java`)
    - **Commit**: b748bcf "Changed home menu and audio effects"
    - **Changes**:
      - Added hard drop sound effect (`hard_drop.wav`)
      - Updated main menu music to looping version
      - Enhanced volume control
      - Improved resource cleanup
    - **Rationale**: Original audio system lacked feedback for important game actions

### Utility Class Modifications

22. **GameConstants.java** (`src/main/java/com/comp2042/utils/GameConstants.java`)
    - **Commit**: cb92033 "Class diagram and changed folder struct for resources"
    - **Changes**:
      - Updated HIGH_SCORE_FILE path from `"highscore.txt"` to `"/highscore.txt"`
    - **Rationale**: Resource path standardization for resource-based file access

23. **HighScoreManager.java** (`src/main/java/com/comp2042/utils/HighScoreManager.java`)
    - **Commit**: cb92033 "Class diagram and changed folder struct for resources"
    - **Changes**:
      - Added `getResourceFilePath()` method for resource-based file access
      - Added `ensureFileExists()` method for file initialization
      - Implemented fallback to user directory (`~/.tetris/highscore.txt`) if resource not writable
      - Enhanced error handling for file operations
    - **Rationale**: Original implementation couldn't handle resources properly; needed robust fallback mechanism

24. **BrickColorManager.java** (`src/main/java/com/comp2042/utils/BrickColorManager.java`)
    - **Commit**: f218fc0 "Refined and added gameplay details"
    - **Changes**:
      - Enhanced color generation for borders and shadows
      - Added darker/lighter color variants
      - Improved color consistency across rendering
    - **Rationale**: Needed consistent color scheme for better visual clarity

25. **MatrixOperations.java** (`src/main/java/com/comp2042/utils/MatrixOperations.java`)
    - **Commit**: f218fc0 "Refined and added gameplay details"
    - **Changes**:
      - Improved collision detection accuracy
      - Enhanced boundary checking
      - Fixed edge case bugs in matrix overlap detection
    - **Rationale**: Original collision detection had rare bugs with T-piece rotation near walls

26. **FontLoader.java** (`src/main/java/com/comp2042/utils/FontLoader.java`)
    - **Commit**: 4b55a16 "Improved design elements throughout game"
    - **Changes**:
      - Changed from digital font to ArcadeClassic font
      - Improved font loading error handling
      - Added fallback font mechanism
    - **Rationale**: Arcade font better fits Tengen Tetris theme than digital display font

### Main Application Modifications

27. **Main.java** (`src/main/java/com/comp2042/Main.java`)
    - **Commit**: b748bcf "Changed home menu and audio effects"
    - **Changes**:
      - Integrated StartMenuPanel with animations
      - Added audio system initialization
      - Enhanced scene management
    - **Rationale**: Needed to coordinate new menu system and audio with application lifecycle

### Resource File Modifications

28. **window_style.css** (`src/main/resources/window_style.css`)
    - **Commit**: cb92033 "Class diagram and changed folder struct for resources"
    - **Changes**:
      - Updated background image URL from `"background.png"` to `"images/background.png"`
    - **Rationale**: CSS path needed updating after resource reorganization

29. **window_style.css** (Earlier modifications)
    - **Commit**: b748bcf "Changed home menu and audio effects"
    - **Changes**:
      - Added ipad-dark-grey button style with arcade aesthetic
      - Added hover and pressed states with transform effects
      - Enhanced text styling for arcade fonts
    - **Rationale**: Needed consistent arcade-style button appearance across all UI panels

30. **window_style.css** (Earlier modification)
    - **Commit**: 4b55a16 "Improved design elements throughout game"
    - **Changes**:
      - Added style classes for all UI panels (gameBoard, sidebarPanel, controlsContainer)
      - Enhanced text styles (scoreClass, levelClass, linesClearedClass)
      - Added pause overlay style with transparency
    - **Rationale**: Centralized styling for consistent visual theme

31. **gameLayout.fxml** (`src/main/resources/gameLayout.fxml`)
    - **Commit**: 4b55a16 "Improved design elements throughout game"
    - **Changes**:
      - Updated layout dimensions for new board size
      - Enhanced visual element positioning
      - Improved BorderPane structure
    - **Rationale**: FXML needed updating to match new visual design

32. **twoPlayerLayout.fxml** (`src/main/resources/twoPlayerLayout.fxml`)
    - **Commit**: 4b55a16 "Improved design elements throughout game"
    - **Changes**:
      - Restructured layout for side-by-side boards
      - Added player-specific styling
      - Enhanced spacing and alignment
    - **Rationale**: Two-player layout needed visual separation and symmetry

### Resource File Additions

33. **arcade_classic.ttf** (`src/main/resources/arcade_classic.ttf`)
    - **Commit**: 4b55a16 "Improved design elements throughout game"
    - **Added**: Custom arcade font for retro aesthetic
    - **Rationale**: Needed authentic retro font matching 1989 Tengen Tetris style

34. **hard_drop.wav** (`src/main/resources/audio/hard_drop.wav`)
    - **Commit**: b748bcf "Changed home menu and audio effects"
    - **Added**: Sound effect for hard drop action
    - **Rationale**: Audio feedback for instant piece placement

35. **background.png** (`src/main/resources/images/background.png`)
    - **Commit**: cb92033 "Class diagram and changed folder struct for resources"
    - **Moved**: From `/resources/` to `/resources/images/`
    - **Rationale**: Better organization of asset types

36. **tetris_logo.png** (`src/main/resources/images/tetris_logo.png`)
    - **Commit**: b748bcf "Changed home menu and audio effects"
    - **Added**: Tetris logo for main menu
    - **Rationale**: Professional branding for start screen

37. **highscore.txt** (`src/main/resources/highscore.txt`)
    - **Commit**: cb92033 "Class diagram and changed folder struct for resources"
    - **Moved**: From root directory to `/resources/`
    - **Rationale**: Game data should be stored with resources

## Unexpected Problems

### Problem 1: JUnit Test Execution - Surefire Plugin Incompatibility
**Description**: After adding comprehensive JUnit 5 test suite (149 tests), running `mvn test` reported "0 tests" executed despite test classes being present.

**Root Cause**: Maven Surefire Plugin version 2.12.4 in original `pom.xml` does not support JUnit 5 (Jupiter). JUnit 5 requires Surefire 2.22.0 or higher.

**Resolution**:
- Updated `maven-surefire-plugin` from 2.12.4 to 3.0.0 in `pom.xml`
- Added `junit-jupiter-params` dependency for parameterized tests
- Result: All 149 tests executed successfully

**Files Modified**: `pom.xml`

**Learning**: Always verify plugin compatibility with dependency versions; JUnit 5 has specific plugin requirements.

---

### Problem 2: Test Visibility Errors - Package-Private Brick Classes
**Description**: `BrickRotatorTest.java` had 26 compilation errors: "IBrick is not public in com.comp2042.logic.bricks; cannot be accessed from outside package". All brick classes (IBrick, TBrick, OBrick, etc.) are package-private.

**Root Cause**: Test class was located in `src/test/java/com/comp2042/game/models/` but brick classes are in `com.comp2042.logic.bricks` package. Java's package-private visibility requires tests to be in the same package.

**Resolution**:
- Moved `BrickRotatorTest.java` from `game/models` package to `logic/bricks` package
- Maintained proper test directory structure: `src/test/java/com/comp2042/logic/bricks/`
- Result: All visibility errors resolved; tests can now access package-private brick classes

**Files Modified**: Moved `BrickRotatorTest.java` to `src/test/java/com/comp2042/logic/bricks/`

**Learning**: Test classes must respect Java visibility rules; place tests in same package as classes they test when dealing with package-private members.

---

### Problem 3: Matrix Dimension Mismatch in Collision Detection Tests
**Description**: `MatrixOperationsTest.java` had 4 `ArrayIndexOutOfBoundsException` failures in collision detection tests. Tests used non-square brick matrices (2×3) but implementation expected 4×4.

**Root Cause**: Actual game implementation uses 4×4 matrices for all Tetromino rotations to simplify rotation logic (even though pieces don't fill entire 4×4 space). Tests incorrectly used minimal rectangular matrices.

**Resolution**:
- Updated all test brick matrices from variable dimensions to standardized 4×4 format
- Example: T-brick changed from `{{0,1,0},{1,1,1}}` to `{{0,1,0,0},{1,1,1,0},{0,0,0,0},{0,0,0,0}}`
- Padded matrices with zeros to match actual game brick format
- Result: All 19 tests in MatrixOperationsTest passing

**Files Modified**: `MatrixOperationsTest.java`

**Learning**: Test data must exactly match production data format; don't make assumptions about implementation details.

---

### Problem 4: Rotation Cycle Test Logic Error
**Description**: `BrickRotatorTest.java` rotation cycle test failed - expected position 0 after full rotation cycle (0→1→2→3→0) but got position 1.

**Root Cause**: Test logic error - after manually advancing through positions 0→1→2→3 using `getNextShape()`, calling `getNextShape()` again gives position 1 (next after 0), not position 0. Test incorrectly verified wrap-around.

**Resolution**:
- Changed test approach: Set position to 3 explicitly, then verify next position is 0
- Used `setCurrentShape(3)` followed by `getNextShape()` to test wrap-around
- Result: Correctly validates rotation cycling from position 3 back to 0

**Code Change**:
```java
// Before (incorrect)
rotator.setCurrentShape(0);
for (int i = 0; i < 4; i++) {
    rotator.getNextShape();
}
assertEquals(0, rotator.getCurrentPosition());

// After (correct)
rotator.setCurrentShape(3);
NextShapeInfo nextInfo = rotator.getNextShape();
assertEquals(0, nextInfo.getPosition());
```

**Files Modified**: `BrickRotatorTest.java`

**Learning**: Test logic must accurately simulate the scenario being tested; avoid off-by-one errors in loop-based tests.

---

### Problem 5: Resource Path Access After Reorganization
**Description**: After moving `highscore.txt` to `/resources/` directory, `HighScoreManager` threw `FileNotFoundException` when trying to write high scores.

**Root Cause**: Resources in JAR files are read-only streams, not writable files. Original code used `new File(path)` which works in development but fails in packaged JAR.

**Resolution**:
- Enhanced `HighScoreManager` with `getResourceFilePath()` method
- Implemented fallback mechanism: Try resource path first, then fall back to user directory (`~/.tetris/highscore.txt`)
- Added `ensureFileExists()` to create directories and files as needed
- Result: High score persistence works in both development and packaged JAR

**Code Addition**:
```java
private String getResourceFilePath() {
    try {
        var resource = getClass().getResource(GameConstants.HIGH_SCORE_FILE);
        if (resource != null) {
            return Paths.get(resource.toURI()).toString();
        }
    } catch (URISyntaxException e) {
        System.err.println("Error getting highscore file path: " + e.getMessage());
    }
    // Fallback to user home directory
    String userHome = System.getProperty("user.home");
    return Paths.get(userHome, ".tetris", "highscore.txt").toString();
}
```

**Files Modified**: `HighScoreManager.java`, `GameConstants.java`

**Learning**: Resources are read-only in JARs; writable data must be stored in user-accessible directories.

---

### Problem 6: Paint to Color Type Casting in Color Tests
**Description**: `BrickColorManagerTest.java` compilation errors: "incompatible types: Paint cannot be converted to Color" when testing shadow colors.

**Root Cause**: `BrickColorManager.getShadowColor()` returns `Paint` type (JavaFX base class) but tests needed `Color` type to verify RGB values. Direct casting without intermediate variable caused type inference issues.

**Resolution**:
- Added intermediate `Paint` variable before casting to `Color`
- Used explicit type declarations for clarity

**Code Change**:
```java
// Before (error)
Color shadowColor = BrickColorManager.getShadowColor(i);

// After (correct)
Paint shadowPaint = BrickColorManager.getShadowColor(i);
Color shadowColor = (Color) shadowPaint;
```

**Files Modified**: `BrickColorManagerTest.java`

**Learning**: When downcasting in Java, use intermediate variables for better type safety and clarity.

---

### Problem 7: Constructor Reflection Test Exception Type
**Description**: `GameSpeedCalculatorTest` constructor test failed - expected `AssertionError` but got `InvocationTargetException`.

**Root Cause**: When using reflection to invoke a constructor that throws an exception, Java wraps the thrown exception in `InvocationTargetException`. The test expected the wrapped exception, not the wrapper.

**Resolution**:
- Changed assertion to expect `InvocationTargetException` instead of `AssertionError`
- The `AssertionError` is still thrown (wrapped inside `InvocationTargetException`)

**Code Change**:
```java
// Before
assertThrows(AssertionError.class, () -> {
    constructor.newInstance();
});

// After
assertThrows(java.lang.reflect.InvocationTargetException.class, () -> {
    constructor.newInstance();
});
```

**Files Modified**: `GameSpeedCalculatorTest.java`

**Learning**: Reflection-invoked methods wrap exceptions in `InvocationTargetException`; always expect the wrapper, not the original exception.

---

### Problem 8: Animated Menu Performance on Low-End Hardware
**Description**: Falling Tetris pieces animation in `StartMenuPanel` caused noticeable frame drops on older computers, particularly with 25 animated pieces.

**Root Cause**: Timeline updating 25 pieces every 50ms (20 FPS) with Gaussian blur effects created performance bottleneck on integrated graphics.

**Resolution**:
- Optimized animation by applying blur only to far pieces (depth < 0.4)
- Implemented depth-based layering to reduce overlapping calculations
- Used grid-based scatter pattern to minimize collision checks
- Result: Smooth 20 FPS animation even on integrated graphics

**Code Optimization**:
```java
// Only apply blur to background pieces
if (depth < 0.4) {
    piecePane.setEffect(new GaussianBlur((1 - depth) * 4));
}
```

**Files Modified**: `StartMenuPanel.java`

**Learning**: Visual effects must be profiled on target hardware; selective application of expensive effects maintains performance.

---

## Technologies Used

- **Java 23** - Programming language
- **JavaFX 21.0.6** - GUI framework
- **Maven 3.9+** - Build automation and dependency management
- **JUnit Jupiter 5.12.1** - Unit testing framework
- **JavaFX Media** - Audio playback
- **JavaFX FXML** - Declarative UI layouts

---

**Game Controls**:
- **←/→**: Move piece left/right
- **↓**: Soft drop (faster descent)
- **↑**: Rotate piece clockwise
- **SPACE**: Hard drop (instant drop)
- **P**: Pause game
- **ESC**: Return to menu

---

**Developed as part of COMP2042 Coursework 2025**

*Enjoy playing Tetris!*
