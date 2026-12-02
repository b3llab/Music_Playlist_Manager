/**
 * Project: Music Playlist Manager
 * Team: Bella Burks, Quanterian Hill, Nyah Chambers
 * Course: Data Structures
 * Date: December 2, 2026
*/

/** 
 * Records that a song was removed
 * so undo puts it back where it was. 
 *
 * @author Quanterian Hill
*/
public class RemoveAction extends EditAction {
  private final Media song;
  private final int index;

  /**
   * Creates a record of a removal.
   *
   * @param song the song that was removed
   * @param index 0-based index it was removed from
   */
  public RemoveAction(Media song, int index) {
    this.song = song;
    this.index = index;
  }

  /**
   * Reverses the removal of a song by reinserting it into the playlist
   * at its original position.
   *
   * @param playlist the playlist where the song will be restored
  */
  @Override
  public void undo(Playlist playlist) {
    playlist.rawInsert(index, song);
  }

  /**
   * Returns a description of the removal action.
   *
   * @return a message identifying the song that was removed
  */  
  @Override
  public String describe() {
    return "Removed \"" + song.getTitle() + "\"";
  }
} // end RemoveAction
