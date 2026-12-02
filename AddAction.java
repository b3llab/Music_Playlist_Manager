/**
 * Project: Music Playlist Manager
 * Team: Bella Burks, Quanterian Hill, Nyah Chambers
 * Course: Data Structures
 * Date: December 2, 2026
*/

/**
 * Represents an action in which a song was added to the playlist.
 * Stores the added song and its original position so the action
 * can be reversed through the undo functionality.
 *
 * @author Quanterian Hill
*/
public class AddAction extends EditAction {
  private final Media song;
  private final int index;
  
  /**
   * Constructs an AddAction object to record an added song.
   *
   * @param song the song that was added
   * @param index 0-based index where it was inserted
   */
  public AddAction(Media song, int index) {
    this.song = song;
    this.index = index;
  }
  /**
   * Reverses an added song by removing it from
   * the playlist at its original position.
   *
   * @param playlist the playlist which the song will be removed
  */
  @Override
  public void undo(Playlist playlist) {
    playlist.rawRemove(index);
  }
  
  /**
   * Returns the addition action.
   *
   * @return a message identifying the added song
  */
  @Override
  public String describe() {
    return "Added \"" + song.getTitle() + "\"";
  }
} // end AddAction
