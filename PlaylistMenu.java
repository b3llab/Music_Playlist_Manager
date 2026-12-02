/**
* Project: Music Playlist Manager
* Team: Bella Burks, Quanterian Hill
* Course: Data Structures
* Date: December 2, 2026
*/

import java.util.Scanner;

/**
  * Manages user-input for the Music Playlist Manager.
  * Displays menu options, collects user input, and calls
  * methods from Playlist and PlaylistControls.
  *
  * @author Bella Burks
*/ 
public class PlaylistMenu {
  private static final int MIN = 1;
  private static final int MAX = 8;
  
  private Playlist playlist;
  private PlaylistControls controls;
  private Scanner sc = new Scanner(System.in); // reads input
  
  /**
    * Creates a PlaylistMenu with a playlist and playlist
    * controls.
    *
    * @param playlist the playlist to manage
    * @param controls the controls to navigate playlist
  */
  public PlaylistMenu(Playlist playlist, PlaylistControls controls){
    this.playlist = playlist;
    this.controls = controls;
  }

  /** Displays main menu. */
  public void displayMenu() {
    int choice;
    do {
      System.out.println("\n*** Music Playlist Manager ***");
      System.out.println("1. Add Song");
      System.out.println("2. Remove Song");
      System.out.println("3. Play Next Song");
      System.out.println("4. Play Previous Song");
      System.out.println("5. Shuffle Playlist");
      System.out.println("6. Undo Last Action");
      System.out.println("7. Display Whole Playlist with Position #s and Total Duration");
      System.out.println("8. Exit");
      System.out.println();
      System.out.print("Enter your choice ==>");

      choice = getChoice();
      takeAction(choice);
    } while (choice != MAX);
  } // end displayMenu 

  /**
    * Gets user's menu choice.
    *
    * @return the user's menu selection
  */
  public int getChoice() {
    int choice;

    // Checks if input is an integer
    while (!sc.hasNextInt()) {
      System.out.println("Invalid input. Please input a number.");
      sc.next();
      System.out.print("Enter your choice again ==>");
    } // while

    choice = sc.nextInt();
    
    // Checks if input is within range
    while (choice < MIN || choice > MAX){
      System.out.println("The choice " + choice + " entered is out of range.");
      System.out.print("Enter the choice again ==> ");
      
      // Checks if input is valid integer
      while(!sc.hasNextInt()){
        System.out.println("Invalid input. Please enter a number.");
        sc.next();
        System.out.print("Enter your choice again ==> ");
      }
      
    choice = sc.nextInt();
    } // while

    // Return valid choice
    return choice;
  } // end getChoice
  
  
  /**
    * Performs different tasks based on the given choice.
    *
    * @param choice the menu option selected by user
  */
  public void takeAction (int choice){

    switch (choice)
    {
      case 1: // User adds song
        break;
      case 2: // User removes song
        break;
      case 3: // User plays next song
        break;
      case 4: // User plays previous song
        break;
      case 5: // User shuffles playlist
        break;
      case 6: // User undo last action
        break;
      case 7: // User displays whole playlist with position #s and total duration
        break;
      case 8: // User exits
        break;
    } // switch
    
  } // end takeAction
  
}// end PlaylistMenu
