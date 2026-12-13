/*
* Problem 1: Escape Room
* 
* V1.0
* 10/10/2019
* Copyright(c) 2019 PLTW to present. All rights reserved
*/
import java.util.Scanner;

/**
 * Create an escape room game where the player must navigate
 * to the other side of the screen in the fewest steps, while
 * avoiding obstacles and collecting prizes.
 */
public class EscapeRoom
{
  /* TO-DO: Process game commands from user input:
      jump over 1 space: player cannot jump over walls [done]
      help: display all possible commands
      end: reach the far right wall, score increase, game ends, if game ends without reaching far right wall, penalty
      replay: shows number of player steps and resets the board, player or another player can play the same board
        
      if player land on a trap, spring a trap to increase score: the program must first check if there is a trap, if none exists, penalty
      Note that you must adjust the score with any method that returns a score
      Optional: create a custom image for player - use the file player.png on disk
    */

  public static void main(String[] args) 
  {      
    // welcome message
    System.out.println("Welcome to EscapeRoom!");
    System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
    System.out.println("pick up all the prizes.\n");
    
    GameGUI game = new GameGUI();
    game.createBoard();

    // size of move
    int m = 60; 
    int score = 0;

    Scanner in = new Scanner(System.in);
    String[] validCommands = { "right", "left", "up", "down",
    "jump", "jr", "jumpleft", "jl", "jumpup", "ju", "jumpdown", "jd",
    "pickup", "p", "quit", "q", "replay", "help", "?"};
  
    // set up game
    boolean play = true;
    while (play)
    {

      // get user command and validate
      System.out.print("Enter command:");
      String input = UserInput.getValidInput(validCommands);

      int px = 0;
      int py = 0;

      if (input.equals("p") || input.equals("pickup"))
      {
        score += game.pickupPrize();
      }
      else if (input.equals("right"))
      {
        px = m;
      }
      else if (input.equals("left"))
      {
        px = -m;
      }
      else if (input.equals("up"))
      {
        py = -m;
      }
      else if (input.equals("down"))
      {
        py = m;
      }
     else if (input.equals("jump")|| (input.equals("jr"))){
        px = 2*m;
      }

      
      else if (input.equals("jumpleft")|| (input.equals("jl"))){
        px = -2*m;
      }
      else if (input.equals("jumpup")|| (input.equals("ju"))){
        py = -2*m;
      }
      else if (input.equals("jumpdown")|| (input.equals("jd"))){
        py = 2*m;
      }
      else if (input.equals("quit")|| (input.equals("q"))){
        play=false;
        break;
        
      }
      else if (input.equals("replay")){
        System.out.println("steps=" + game.getSteps());
        score+=game.replay();
      }
      else if (input.equals("help")|| (input.equals("?"))){
  
        System.out.println("Commands:");
        System.out.println("right, left, up, down all move you one space in that direction. This gives you a point for avoiding the trap. ");
        System.out.println("jump [defaults right] (or jr) moves you 2 to the right, jumpleft (or jl) moves you 2 to the left, jumpup (or ju) moves you 2 to the up, jumpdown (or jd) moves you 2 to the down direction. This gives you 2 points for avoiding the trap.");
        System.out.println("p or pickup, picks up a coin which gives you 10 points.");
        System.out.println("springing a trap (laid about at random squares) will loses 5 points.");
        System.out.println("Making an illegal move (hitting a wall, going off the grid, etc.) will cost you 5 points.");
        System.out.println("Getting to the end is 10 points.");
        System.out.println("replay will show steps and restart the board");
        System.out.println("q or quit will end the game");
      }

      if (px != 0 || py != 0)
      {
        int moveScore = game.movePlayer(px, py);
        if (moveScore == 0)
        {
          score++;
          if (game.isTrap(0,0)){
            score+=game.springTrap(0,0);
          }
        }
        else
        {
          score += moveScore;
        }
      }
    
      /* uncomment when user quits */
      // play = false;
    }

    score += game.endGame();

    System.out.println("score=" + score);
    System.out.println("steps=" + game.getSteps());
  }
}

        
