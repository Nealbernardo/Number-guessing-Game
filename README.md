# Number Guessing Game: Lives & Hot-Cold Edition

A take on the classic guessing game, made as a Java Swing desktop app in NetBeans. The game picks a secret number from 1 to 100 and you have 7 lives to find it. After each wrong guess it tells you whether to go higher or lower, and a temperature meter shows how close you were.

![Number Guessing Game](screenshot.png)

## How to play

1. Type a number from 1 to 100 and press **Guess**.
2. If you're wrong, you lose a life. The game tells you to go higher or lower, and the temperature meter goes from Freezing to Burning the closer you get.
3. Stuck? Press **Hint** for a clue. It costs 1 life.
4. Find the number before your 7 lives run out to win the round.

Press **Restart** whenever you want a new number.

## Features

- Higher or lower feedback after every wrong guess
- 7 lives per round, shown at the top of the window
- A temperature meter that rates how close each guess was
- A score that goes up each time you win
- A guess history listing every number you've tried in the round
- Hints that cost a life
- A restart button for a fresh round
- Input checks, so only whole numbers from 1 to 100 are accepted
- A dark theme with color-coded feedback

## Tech stack

Java with Swing (`JFrame`, `JButton`, `JLabel`, `JOptionPane`). No libraries or build tools beyond the JDK.

## Running it

You need the Java JDK, version 8 or newer.

**In NetBeans:** create a Java project, put `NumberGuessingGame.java` in a package named `numberguessinggame`, and press Run.

**From the command line:**

```bash
git clone https://github.com/Nealbernardo/Number-guessing-Game.git
cd Number-guessing-Game
javac -d out src/numberguessinggame/NumberGuessingGame.java
java -cp out numberguessinggame.NumberGuessingGame
```
