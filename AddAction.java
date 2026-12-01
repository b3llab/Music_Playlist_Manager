/**
* Project: Music Playlist Manager
* Team: Bella Burks, ...
* Course: Data Structures
* Date: December 2, 2026
*/

/** Records that a song was added, so undo removes it. */
public class AddAction extends EditAction {
  private final Media song;
  private final int index;

  /**
   * Creates a record of an add.
   *
   * @param song the song that was added
   * @param index 0-based index where it was inserted
   */
  public AddAction(Media song, int index) {
    this.song = song;
    this.index = index;
  }

  @Override
  public void undo(Playlist playlist) {
    playlist.rawRemove(index);
  }

  @Override
  public String describe() {
    return "Added \"" + song.getTitle() + "\"";
  }
} // end AddAction
