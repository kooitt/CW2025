# Tetris Game

A modern implementation of the classic Tetris game built with JavaFX inspired by the 1989 Tengen Tetris, featuring smooth animations, sound effects, and a polished user interface.

![Java](https://img.shields.io/badge/Java-23-orange)
![JavaFX](https://img.shields.io/badge/JavaFX-21.0.6-blue)
![Maven](https://img.shields.io/badge/Maven-3.9+-green)
![License](https://img.shields.io/badge/License-MIT-yellow)

## Table of Contents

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

### Prerequisites

- **Java Development Kit (JDK) 21 or higher**
  - Download from [Oracle](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://openjdk.org/)
- **Apache Maven 3.9+**
  - Download from [Maven Official Site](https://maven.apache.org/download.cgi)
- **JavaFX 21.0.6** (automatically managed by Maven)

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd CW2025
   ```

2. **Verify prerequisites**
   ```bash
   java -version
   mvn -version
   ```

3. **Install dependencies**
   ```bash
   mvn clean install
   ```

### Running the Game

#### Using Maven (Recommended)
```bash
mvn javafx:run
```

#### Using Compiled JAR
```bash
mvn clean package
java -jar target/CW2025-1.0-SNAPSHOT.jar
```

## How to Play

### Controls

| Key | Action |
|-----|--------|
| **←** (Left Arrow) | Move piece left |
| **→** (Right Arrow) | Move piece right |
| **↓** (Down Arrow) | Soft drop (faster descent) |
| **↑** (Up Arrow) | Rotate piece clockwise |
| **SPACE** | Hard drop (instant drop) |
| **P** | Pause game |
| **ESC** | Return to menu |

### Scoring

- **Single Line**: 50 points
- **Double Lines**: 200 points (50 × 2²)
- **Triple Lines**: 450 points (50 × 3²)
- **Tetris (4 lines)**: 800 points (50 × 4²)
- **Hard Drop Bonus**: 30 points per piece

### Level Progression

- Complete 10 lines to advance to the next level
- Each level increases game speed
- Speed formula: `400ms - (level-1) × 30ms`
- Minimum speed cap at 100ms

## Project Structure

```
CW2025/
├── src/
│   ├── main/
│   │   ├── java/com/comp2042/
│   │   │   ├── Main.java                  # Application entry point
│   │   │   ├── audio/                     # Audio management
│   │   │   │   └── AudioManager.java
│   │   │   ├── game/
│   │   │   │   ├── events/                # Event system
│   │   │   │   │   ├── ClearRow.java
│   │   │   │   │   ├── EventSource.java
│   │   │   │   │   ├── KeyInputHandler.java
│   │   │   │   │   └── ...
│   │   │   │   └── models/                # Core game models
│   │   │   │       ├── SimpleBoard.java
│   │   │   │       └── MatrixOperations.java
│   │   │   ├── logic/
│   │   │   │   └── bricks/                # Tetromino implementations
│   │   │   │       ├── Brick.java         # Interface
│   │   │   │       ├── IBrick.java        # I-piece
│   │   │   │       ├── TBrick.java        # T-piece
│   │   │   │       ├── RandomBrickGenerator.java
│   │   │   │       └── ...
│   │   │   ├── ui/
│   │   │   │   ├── controllers/           # UI controllers
│   │   │   │   ├── panels/                # UI panels
│   │   │   │   └── renderers/             # Rendering logic
│   │   │   └── utils/                     # Utility classes
│   │   │       ├── BrickColorManager.java
│   │   │       ├── BrickRotator.java
│   │   │       └── GameSpeedCalculator.java
│   │   └── resources/                     # Assets
│   │       ├── audio/                     # Music and sound effects
│   │       ├── images/                    # Graphics
│   │       └── fxml/                      # UI layouts
│   └── test/
│       └── java/com/comp2042/             # Unit tests
│           ├── game/
│           │   ├── events/
│           │   └── models/
│           ├── logic/
│           │   ├── bricks/
│           │   └── workflow/
│           └── utils/
├── javadocs/                              # Generated API documentation
├── pom.xml                                # Maven configuration
└── README.md                              # This file
```

## Architecture

### Design Patterns

- **MVC (Model-View-Controller)** - Separation of game logic, UI, and control flow
- **Observer Pattern** - Event-driven architecture for game events
- **Strategy Pattern** - Different brick types implementing common interface
- **Singleton Pattern** - Audio manager and game state management
- **Factory Pattern** - Random brick generation

### Key Components

#### 1. Game Board (`SimpleBoard`)
- Manages the game grid (10×20 cells)
- Handles piece movement and collision detection
- Processes row clearing and scoring

#### 2. Brick System
- **Interface**: `Brick` - Common contract for all pieces
- **Implementations**: 7 Tetromino types with rotation matrices
- **Generator**: `RandomBrickGenerator` - Produces random pieces

#### 3. Event System
- **Event Types**: Move, Rotate, Drop, Clear
- **Handlers**: `KeyInputHandler` for user input
- **Listeners**: Decoupled event processing

#### 4. Rendering
- **Board Renderer**: Draws game grid and pieces
- **Brick Renderer**: Renders individual Tetrominos
- **Color Manager**: Manages piece colors and themes

## Testing

The project includes comprehensive JUnit 5 test coverage with **149 tests** across all major components.

### Running Tests

```bash
# Run all tests
mvn test

# Run tests with coverage report
mvn test jacoco:report

# Run specific test class
mvn test -Dtest=SimpleBoardTest
```

### Test Structure

```
src/test/java/com/comp2042/
├── game/events/          # Event system tests (9 tests)
├── game/models/          # Core model tests (40 tests)
├── logic/bricks/         # Brick logic tests (33 tests)
├── logic/workflow/       # Workflow tests (37 tests)
└── utils/                # Utility tests (30 tests)
```

### Test Coverage

- **MatrixOperationsTest** (19 tests) - Matrix operations, collision detection
- **SimpleBoardTest** (21 tests) - Game board logic, piece movement
- **BrickRotatorTest** (18 tests) - Rotation mechanics
- **ScoreTest** (23 tests) - Scoring system, level progression
- **BrickColorManagerTest** (17 tests) - Color management
- **RandomBrickGeneratorTest** (15 tests) - Brick generation
- **GameSpeedCalculatorTest** (13 tests) - Speed calculations
- **ClearRowTest** (23 tests) - Row clearing logic

All tests pass successfully with 0 failures.

## Documentation

### JavaDoc

Complete API documentation is available in the `javadocs/` directory.

**View Documentation:**
1. Open `javadocs/index.html` in a web browser
2. Navigate through packages and classes
3. Use search functionality to find specific elements

**Generate JavaDocs:**
```bash
mvn javadoc:javadoc
```

### Key Classes Documentation

- **SimpleBoard** - Core Tetris game board implementation
- **Brick** - Interface for all Tetromino pieces
- **BrickRotator** - Handles piece rotation logic
- **MatrixOperations** - Matrix manipulation utilities
- **AudioManager** - Audio playback management
- **GameSpeedCalculator** - Level-based speed calculations

## Build and Deployment

### Building the Project

```bash
# Clean and compile
mvn clean compile

# Run tests
mvn test

# Package as JAR
mvn package

# Generate JavaDoc
mvn javadoc:javadoc
```

### Running the JAR

```bash
java -jar target/CW2025-1.0-SNAPSHOT.jar
```

### Build Configuration

The project uses Maven with the following key plugins:
- **maven-compiler-plugin** - Java 23 compilation
- **maven-surefire-plugin** - JUnit 5 test execution
- **javafx-maven-plugin** - JavaFX application management
- **maven-javadoc-plugin** - API documentation generation

## Technologies Used

### Core Technologies
- **Java 23** - Programming language
- **JavaFX 21.0.6** - GUI framework
- **Maven** - Build automation and dependency management

### Testing
- **JUnit Jupiter 5.12.1** - Unit testing framework
- **JUnit Jupiter Params** - Parameterized tests

### Libraries
- **JavaFX Controls** - UI components
- **JavaFX FXML** - Declarative UI layouts
- **JavaFX Media** - Audio playback

## Game Features Details

### Score Calculation
The scoring system rewards strategic play:
- Line clears use quadratic scoring: `50 × lines²`
- Hard drops provide instant placement bonus
- Level progression based on total lines cleared

### Speed System
Game speed increases with level:
- Formula: `speed = max(100, 400 - (level - 1) × 30)` milliseconds
- Minimum speed: 100ms (fastest)
- Initial speed: 400ms (level 1)

### Brick Rotation
- All pieces rotate using pre-calculated rotation matrices
- Wall kick system prevents invalid rotations
- 4×4 matrix representation for consistent rotation

## Contributing

Contributions are welcome! Please follow these guidelines:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

### Code Style
- Follow Java naming conventions
- Add JavaDoc comments for public methods
- Include unit tests for new features
- Maintain test coverage above 80%

## Development History

Recent improvements:
- ✓ Complete JavaDoc documentation
- ✓ Comprehensive JUnit test suite (149 tests)
- ✓ Improved game dynamics and animations
- ✓ Enhanced home menu and audio effects
- ✓ Refined gameplay details
- ✓ Fixed ghost brick rendering
- ✓ Improved hard drop mechanics
- ✓ Reorganized codebase structure

## License

This project is licensed under the MIT License - see the LICENSE file for details.

---

**Developed as part of COMP2042 Coursework 2025**

*Enjoy playing Tetris!* 🎮
