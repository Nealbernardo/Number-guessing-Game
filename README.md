# Number Guessing Game: Lives & Hot-Cold Edition

**[▶ Live demo](https://nealbernardo.github.io/Number-guessing-Game/)**

A take on the classic guessing game, written in JavaScript. The game picks a secret number from 1 to 100 and you have 7 lives to find it. After each wrong guess it tells you whether to go higher or lower, and a temperature meter shows how close you were.

![Number Guessing Game](screenshot.png)

## How to play

1. Type a number from 1 to 100 and press **Guess**.
2. If you're wrong, you lose a life. The game tells you to go higher or lower, and the temperature meter goes from cold to hot the closer you get.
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

JavaScript, with HTML and CSS for the layout. There are no frameworks and no build step.

## Running it

1. Clone the repository:
   ```bash
   git clone https://github.com/<your-username>/number-guessing-game.git
   ```
2. Open `index.html` in your browser.

If you're editing the code, open the folder in VS Code and use the Live Server extension so the page reloads when you save.
