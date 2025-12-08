# Tetris Game - JavaDoc Documentation

This directory contains the complete JavaDoc documentation for the Tetris game.

## Overview

The documentation covers all packages and classes in the Tetris game codebase, providing detailed information about:
- Class structures and relationships
- Method signatures and parameters
- Field descriptions
- Constructor details
- Package organization

## Package Structure

### Main Packages

- **com.comp2042** - Main application entry point
  - `Main.java` - Application launcher

- **com.comp2042.audio** - Audio management
  - `AudioManager.java` - Handles background music and sound effects

- **com.comp2042.game.events** - Game event handling
  - Event classes for user input, row clearing, and game state changes
  - Input event listeners and handlers

- **com.comp2042.game.models** - Core game models
  - `SimpleBoard.java` - Main Tetris game board logic
  - `MatrixOperations.java` - Matrix manipulation utilities

- **com.comp2042.logic.bricks** - Tetromino brick implementations
  - All 7 Tetris brick types (I, T, S, O, Z, L, J)
  - `Brick` interface
  - `RandomBrickGenerator.java` - Random brick generation

- **com.comp2042.ui.controllers** - UI controllers
  - Game controllers for different screens
  - Scene management

- **com.comp2042.ui.panels** - UI panel components
  - Game panels for rendering and interaction

- **com.comp2042.ui.renderers** - Rendering components
  - Board renderer
  - Brick renderers

- **com.comp2042.utils** - Utility classes
  - `BrickColorManager.java` - Brick color management
  - `BrickRotator.java` - Brick rotation logic
  - `GameSpeedCalculator.java` - Game speed calculations
  - `MatrixOperations.java` - Matrix operations

## Viewing the Documentation

To view the documentation:

1. Open `index.html` in a web browser
2. Navigate through packages using the left sidebar
3. Click on class names to view detailed documentation
4. Use the search functionality to find specific classes or methods

## Key Features

- **Comprehensive Coverage**: Documentation for all 64+ classes
- **Cross-References**: Links between related classes and methods
- **Search Functionality**: Fast search across all documentation
- **Tree View**: Hierarchical view of class relationships
- **Index**: Alphabetical index of all classes, methods, and fields

## Generated

- **Date**: December 8, 2025
- **Tool**: Maven JavaDoc Plugin 3.12.0
- **Java Version**: 23
- **Project Version**: 1.0-SNAPSHOT

## Navigation Tips

- Use the **Overview** page to see all packages
- Use the **Tree** view to understand class hierarchies
- Use the **Index** to quickly find specific elements
- Use the **Search** feature for keyword searches

## Important Classes

Some key classes to explore:

1. **SimpleBoard** - Core Tetris game logic
2. **Brick** - Interface for all Tetromino types
3. **AudioManager** - Audio playback management
4. **BrickRotator** - Handles brick rotation mechanics
5. **MatrixOperations** - Matrix manipulation for game board
6. **GameSpeedCalculator** - Calculates game speed based on level

---

For questions or issues with the codebase, refer to the project documentation or contact the development team.
