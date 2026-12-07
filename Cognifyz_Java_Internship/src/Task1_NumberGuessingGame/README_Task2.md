# Cognifyz Technologies – Software Development Internship

## Level 1 – Task 1: Number Guessing Game

### 1. Project Overview

The Number Guessing Game is a simple text-based Java application developed as part of the Cognifyz Technologies Software Development Internship.

The computer generates a random number between 1 and 100, and the player must guess the correct number.

### 2. Objective

To develop a basic text-based game using Java conditional statements and game logic.

### 3. Game Rules

1. The computer generates a random number between 1 and 100.
2. The player enters a guessed number.
3. If the guess is smaller than the secret number, the game displays "Too low!"
4. If the guess is greater than the secret number, the game displays "Too high!"
5. If the guess is correct, the game displays a winning message.
6. The game displays the total number of valid guesses.

### 4. Technologies Used

- Programming Language: Java
- IDE: IntelliJ IDEA
- Scanner class for user input
- Random class for number generation

### 5. Java Concepts Used

- Variables and data types
- Scanner and Random classes
- If-else conditional statements
- While loop
- Break and continue statements
- Input validation

### 6. Project Structure

```text
Task1_Game/
├── src/
│   └── task1_game/
│       └── NumberGuessingGame.java
├── Screenshots/
└── README.md
```

### 7. How to Run the Program

1. Open the project in IntelliJ IDEA.
2. Open `NumberGuessingGame.java`.
3. Click the Run button.
4. Enter a number between 1 and 100 in the console.
5. Follow the hints until you guess the correct number.

### 8. Testing

The following scenarios are included in the testing plan:

- Guess smaller than the secret number.
- Guess greater than the secret number.
- Enter the correct number.
- Enter zero.
- Enter a number greater than 100.
- Enter non-numeric input.

Non-numeric input is handled using Scanner input validation to prevent InputMismatchException.

### 9. Expected Output

The program displays whether the guess is too low or too high. When the player guesses correctly, it displays a congratulations message and the total number of attempts.

### 10. Conclusion

This project demonstrates the use of Java conditional statements, loops, random number generation, and input validation to develop a simple interactive console-based game.

**Internship:** Cognifyz Technologies  
**Domain:** Software Development  
**Level:** Level 1 – Beginner  
**Task:** Task 1 – Text-Based Game  
**Programming Language:** Java