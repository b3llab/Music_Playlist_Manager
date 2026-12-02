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
	public PlaylistMenu(Playlist playlist, PlaylistControls controls) {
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
  sc.nextLine();

		// Checks if input is within range
		while (choice < MIN || choice > MAX) {
			System.out.println("The choice " + choice + " entered is out of range.");
			System.out.print("Enter the choice again ==> ");

			// Checks if input is valid integer
			while(!sc.hasNextInt()) {
				System.out.println("Invalid input. Please enter a number.");
				sc.next();
				System.out.print("Enter your choice again ==> ");
			}

			choice = sc.nextInt();
   sc.nextLine();
		} // while

		// Return valid choice
		return choice;
	} // end getChoice


	/**
	  * Performs different tasks based on the given choice.
	  *
	  * @param choice the menu option selected by user
	*/
	public void takeAction (int choice) {

		switch (choice)
		{
		case 1: // User adds song
			addSongMenu();
			break;
		case 2: // User removes song
			removeSongMenu();
			break;
		case 3: // User plays next song
			controls.playNext();
			break;
		case 4: // User plays previous song
			controls.playPrevious();
			break;
		case 5: // User shuffles playlist
			controls.shuffle();
			break;
		case 6: // User undo last action
			String undone = playlist.undo();

			if (undone == null) {
				System.out.println("There are no actions to undo.");
			} else {
				System.out.println("Undid: " + undone);
			}
			break;
		case 7: // User displays whole playlist with position #s and total duration
			System.out.println(playlist.display());
			break;
		case 8: // User exits
			System.out.println("Exiting Music Playlist Manager.");
			break;
		} // switch

	} // end takeAction



	// *** Helper Methods ***

	/**
	 * Collects song information and adds the song
	 * to the selected position in the playlist.
	*/
	private void addSongMenu() {
		System.out.print("Enter song title: ");
		String title = sc.nextLine();

		System.out.print("Enter artist name: ");
		String artist = sc.nextLine();

		int duration = getIntInput("Enter song duration in seconds: ");

		Song song = new Song(title, artist, duration);

		System.out.println("\nWhere would you like to add the song?");
		System.out.println("1. Beginning");
		System.out.println("2. End");
		System.out.println("3. Specific position");

		int location = getIntInput("Enter your choice: ");

		boolean added = false;

		if (location == 1) {
			added = playlist.addFirst(song);
		} else if (location == 2) {
			added = playlist.addLast(song);
		} else if (location == 3) {
			int position = getIntInput(
			                   "Enter position (1-" + (playlist.size() + 1) + "): ");

			if (position >= 1 && position <= playlist.size() + 1) {
				added = playlist.addAt(position, song);
			} else {
				System.out.println("Invalid position.");
				return;
			}
		} else {
			System.out.println("Invalid selection.");
			return;
		}

		if (added) {
			System.out.println("Song added successfully!");
		} else {
			System.out.println("A song with that title already exists.");
		}
	} // end addSongMenu


	/**
	 * Allows users to remove a song by title or position.
	*/
	private void removeSongMenu() {
		if (playlist.isEmpty()) {
			System.out.println("The playlist is empty.");
			return;
		}

		System.out.println("\nHow would you like to remove a song?");
		System.out.println("1. Search by title");
		System.out.println("2. Remove by position");

		int choice = getIntInput("Enter your choice: ");

		Media removed = null;

		if (choice == 1) {
			System.out.print("Enter song title: ");
			String title = sc.nextLine();

			removed = playlist.removeByTitle(title);

		} else if (choice == 2) {
			int position = getIntInput(
			                   "Enter song position (1-" + playlist.size() + "): ");

			if (position >= 1 && position <= playlist.size()) {
				removed = playlist.removeAtPosition(position);
			} else {
				System.out.println("Invalid position.");
				return;
			}

		} else {
			System.out.println("Invalid selection.");
			return;
		}

		if (removed != null) {
			System.out.println("Removed: " + removed.getTitle());
		} else {
			System.out.println("Song not found.");
		}
	} // end removeSongMenu


	/**
	 * Prompts the user for an integer and validates the input.
	 *
	 * @param prompt the message displayed to the user
	 * @return the integer entered by the user
	 */
	private int getIntInput(String prompt) {
		int number;

		System.out.print(prompt);

		while (!sc.hasNextInt()) {
			System.out.println("Invalid input. Please enter a number.");
			sc.nextLine();
			System.out.print(prompt);
		}

		number = sc.nextInt();
		sc.nextLine(); // Clears the remaining newline

		return number;
	} // end getIntInput


}// end PlaylistMenu
