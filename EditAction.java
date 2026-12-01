/**
* Project: Music Playlist Manager
* Team: Bella Burks, ...
* Course: Data Structures
* Date: December 2, 2026
*/

/**
 * Abstract base for a reversible playlist edit. Each subclass knows how to
 * undo itself; Playlist calls undo() without caring which kind it is
 * (polymorphism). Instances are stored on a LinkedStack.
 */
public abstract class EditAction {

  /**
   * Reverses this edit on the given playlist.
   *
   * @param playlist the playlist to modify
   */
  public abstract void undo(Playlist playlist);

  /** @return a short human-readable description of the edit */
  public abstract String describe();
} // end EditAction
