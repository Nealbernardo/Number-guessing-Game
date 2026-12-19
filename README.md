# Number Guessing Game

A classic number guessing game that runs in the terminal, written in Java. The computer picks a secret number from 1 to 100, and you keep guessing until you find it.

## How to play

1. Type a number from 1 to 100 and press Enter.
2. The game tells you if your guess is too low or too high.
3. Keep guessing until you get it right. The game then shows how many tries it took and gives you a rating.
4. Type `yes` to play again, or anything else to quit.

## Features

- Too low or too high feedback after every guess
- A warning if your guess is outside 1 to 100
- A count of how many guesses you made
- A rating at the end: 3 guesses or fewer, 7 or fewer, or more
- A play again option

## Tech stack

Java, using `Scanner` for keyboard input and `Random` for the secret number. No libraries or build tools.

## Running it

You need the Java JDK (version 8 or newer).

1. Clone the repository:
   ```bash
   git clone https://github.com/Nealbernardo/number-guessing-game.git
   cd number-guessing-game
   ```
2. Compile and run:
   ```bash
   javac NumberGuessingGame.java
   java NumberGuessingGame
   ```
