/**
 * Project: Music Playlist Manager
 * Team: Bella Burks, Quanterian Hill, Nyah Chambers
 * Course: Data Structures
 * Date: December 2, 2026
*/

/**
 * Represents when the playlist was shuffled.
 * Stores the original order of the songs so the shuffle can
 * be reversed through undo.
 *
 * @author Quanterian Hill
*/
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
  /**
   * Reverses the shuffle by restoring the playlist to its
   * original order.
   *
   * @param playlist the playlist whose original order will be restored
  */
  @Override
  public void undo(Playlist playlist) {
    playlist.rawRestoreOrder(previousOrder);
  }

  /**
   * Returns a description of the shuffle action.
   *
   * @return a message indicating that the playlist was shuffled
  */
  @Override
  public String describe() {
    return "Shuffled playlist";
  }
} // end ShuffleAction
