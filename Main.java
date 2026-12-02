/**
* Project: Music Playlist Manager
* Team: Bella Burks, Quanterian Hill, Nyah Chambers
* Course: Data Structures
* Date: December 2, 2026
*/

/**
  * Starts the Music Playlist Manager application.
  * Initializes playlist, playlist controls, and menu
  * to start application.
  *
  * @author Bella Burks
*/
public class Main{
 /**
 * Starts the Music Playlist Manager.
 *
 * @param args command-line arguments
 */
public static void main(String[] args){ 
 // Create playlist
 Playlist playlist = new Playlist();
 
 // Create playlist controls
 PlaylistControls controls = new PlaylistControls(playlist);
 
 // Create and display menu
 PlaylistMenu menu = new PlaylistMenu(playlist, controls);
 menu.displayMenu(); // starts CLI
}
 
} // end Main
