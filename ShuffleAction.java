/**
* Project: Music Playlist Manager
* Team: Bella Burks, ...
* Course: Data Structures
* Date: December 2, 2026
*/

/** Records the order before a shuffle, so undo restores it. */
public class ShuffleAction extends EditAction {
  private final Media[] previousOrder;

  /**
   * Creates a record of a shuffle.
   *
   * @param previousOrder songs in their original order
   */
  public ShuffleAction(Media[] previousOrder) {
    this.previousOrder = previousOrder.clone();
  }

  @Override
  public void undo(Playlist playlist) {
    playlist.rawRestoreOrder(previousOrder);
  }

  @Override
  public String describe() {
    return "Shuffled playlist";
  }
} // end ShuffleAction
