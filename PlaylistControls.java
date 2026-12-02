/**
 * Project: Music Playlist Manager
 * Team: Bella Burks, Quanterian Hill, Nyah Chambers
 * Course: Data Structures
 * Date: December 2, 2026
*/

/**
 * Handles playlist functionality, including playing
 * the next song, playing the previous song, 
 * shuffling the playlist, and undoing an action.
 *
 * @author Bella Burks
*/
public class PlaylistControls {
  private Playlist playlist;

  /**
   * Creates a PlaylistControls with a playlist.
   *
   * @param playlist the playlist the cotroller manages
  */
  public PlaylistControls(Playlist playlist) {
    this.playlist = playlist;
  }

  /**
   * Moves to and plays the next song in the playlist.
   * Displays a message if there is no next song.
  */
  public void playNext() {
    Media song = playlist.next();

    if (song == null) {
      if (playlist.isEmpty()) {
        System.out.println("The playlist is empty.");
      } else {
        System.out.println("There is no next song.");
      }
    } else if (song instanceof Playable) {
      ((Playable) song).play();
    }
  } // end playNext

  /**
   * Moves to and plays the previous song in the playlist.
   * Displays a message if there is no previous song.
  */
  public void playPrevious() {
    Media song = playlist.previous();

    if (song == null) {
      if (playlist.isEmpty()) {
        System.out.println("The playlist is empty.");
      } else {
        System.out.println("There is no previous song.");
      }
    } else if (song instanceof Playable) {
      ((Playable) song).play();
    }
  } // end playPrevious

  /**
   * Randomly rearranges the songs in the playlist.
   * Displays the updated playlist after shuffling.
  */
  public void shuffle() {
    if (playlist.size() < 2) {
      System.out.println("Add at least two songs to shuffle.");
      return;
    }

    playlist.shuffle();
    System.out.println("Playlist shuffled!");
    System.out.println(playlist.display());
  } // end shuffle

/**
 * Undoes the most recent playlist edit.
*/
public void undo() {
    String result = playlist.undo();

    if (result == null) {
        System.out.println("There are no actions to undo.");
    } else {
        System.out.println("Undone: " + result);
        System.out.println(playlist.display());
    }
} // end undo
  
} // end PlaylistControls
