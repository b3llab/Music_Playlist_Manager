/**
* Project: Music Playlist Manager
* Team: Bella Burks, ...
* Course: Data Structures
* Date: December 2, 2026
*/

/** Records that a song was removed, so undo puts it back where it was. */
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

  @Override
  public void undo(Playlist playlist) {
    playlist.rawInsert(index, song);
  }

  @Override
  public String describe() {
    return "Removed \"" + song.getTitle() + "\"";
  }
} // end RemoveAction
