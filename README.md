# Chess V1.0

<img width="731" height="533" alt="Screenshot 2026-12-14 201349" src="https://github.com/user-attachments/assets/23065864-1351-47e3-90e5-7164ff57cb58" />


A desktop chess application developed from scratch in Java using Swing. This project was created out of my personal interest in chess and programming. I used this project to further myself into algorithms and object oriented programming.

## Features
- Interactive graphical chessboard
- Local two-player gameplay
- Movement and capture validation
- Piece obstruction and path validation
- Kingside and queenside castling
- Pawn promotion
- En passant
- King movement safety and attack detection
- Custom board positions using a semi-FEN piece-placement notation

## Project Structure
| Class | Purpose |
| --- | --- |
| 'Main | Delegates button clicks | 
| 'VisualBoard' | Graphical and piece rendering |
| 'LogicBoard' | Internal board representation |
| 'MoveController' | Coordinates player moves and turns |
| 'ValidateMove' | Valides piece movement |
| 'KingSafety' | Detects attacked squares and validates king safety |
| 'Piece' | Represents individual chess pieces |
| 'PieceColor' | Defines piece colors |
| 'PieceType' | Defines piece types |

## Current Limitations
Chess V1.0 is a playable prototype rather than a complete chess application

The Following features are incomplete or not implemented
- Check and checkmate
- Stalemate and draw detection
- Undepromotion
- FEN support is limited to piece placement
- No computer opponent

## Development Experience
Development began in October 2026 of my first year of college as a personal project to improve my Java programming abilities.
Throughout development, I gained more experience with gui, 2D arrays, OOP, algorithms, debugging, and classes. 
This project allowed me to realize how much architecture, maintainability and planning matter. Going forward I will be approaching my projects differently to account for all of this and make my programming experience easier and projects maintainable along the way.

## Running the game
1. Clone or download this repository
2. Open the project in a java-compatible IDE
3. Run 'Main.java' with the project root as the working directory.
