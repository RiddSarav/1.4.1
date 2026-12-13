# The Game

Point A to Point B is our submission for PLTW 1.4.1. It's a Java game (with a simplistic name) where you try to reach the far-right side of the board without hitting a trap and collect coins along the way. We adapted the game so that the longer you stay alive the more points you get but it equally increases the risk of a deduction by hitting a trap.  

When you run it the board opens in a seperate window and commands and textual output is given in the terminal window. 

## Game instructions

| Command | What it does |
| --- | --- |
| `right`, `left`, `up`, `down` | Move one space in that direction. A successful move earns 1 point before any trap penalty. |
| `jump` or `jr`, `jumpleft` or `jl`, `jumpup` or `ju`, `jumpdown` or `jd` | Jump two spaces to the right, left, up, or down. `jump` defaults to right. The help menu lists 2 points for a successful jump. |
| `p` or `pickup` | Pick up a coin on your current square for 10 points. |
| `replay` | Show your step count and restart the same board. |
| `q` or `quit` | End the game and display your final score and step count. |
| `help` or `?` | Show the command list. |

Landing on a hidden trap costs 5 points. Hitting a wall or going off the grid also costs 5 points. Reaching the far-right side earns 10 points when you quit or replay.


## Team contributions

- **Dhruv** created the backlog, fixed compile errors, added replay and quit, wrote the help menu, and handled invalid input.
- **Riddhish** implemented coin pickup, basic movement, and jumping, checked `isTrap` and `springTrap` and updated scoring, and performed the final code test.

## Project backlog

[View the Kanban board on GitHub](https://github.com/users/RiddSarav/projects/1).

<details>
<summary>Kanban board snapshot</summary>

| Issue | Task | Contributor |
| --- | --- | --- |
| #11 | Create the backlog | Dhruv |
| #12 | Fix compile errors | Dhruv |
| #13 | Handle pickup | Riddhish |
| #14 | Implement basic movement | Riddhish |
| #2 | Implement jump movement | Riddhish |
| #5 | Add replay and quit | Dhruv |
| #4 | Check `isTrap` and `springTrap` and update scoring | Riddhish |
| #6 | Add a help menu | Dhruv |
| #7 | Handle invalid inputs | Dhruv |
| #8 | Run the final code test | Riddhish |

</details>

## Pair programming

All Git commits were made from Riddhish’s laptop. We pair-programmed on it because Dhruv’s code was split between his personal and school laptops, so he also wrote his changes on Riddhish’s laptop.

We received permission to make Git commits outside school over the weekend because we present on Monday.
