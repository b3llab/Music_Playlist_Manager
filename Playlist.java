/**
 * Project: Music Playlist Manager
 * Team: Bella Burks, Quanterian Hill, Nyah Chambers
 * Course: Data Structures
 * Date: December 2, 2026
*/

import java.util.Random;

/**
 * Manages the playlist. Connects Media objects to the doubly linked list
 * and handles adding, removing, navigating, shuffling, undoing, and
 * calculating total duration. Edits are recorded on a LinkedStack so they
 * can be undone. User-facing positions are 1-based. Durations are treated
 * as seconds.
 *
 * @author Quanterian Hill
*/
public class Playlist {
  private final String name;
  private final DoublyLinkedList<Media> songs;
  private final LinkedStack<EditAction> history;
  private Node<Media> current;
  private final Random random;

  /** Creates an empty playlist named "My Playlist". */
  public Playlist() {
    this("My Playlist");
  }

  /**
   * Creates an empty playlist.
   *
   * @param name playlist name
  */
  public Playlist(String name) {
    this(name, new Random());
  }

  /**
   * Creates an empty playlist with a supplied Random (useful for testing).
   *
   * @param name playlist name
   * @param random randomness source for shuffle
  */
  public Playlist(String name, Random random) {
    this.name = name;
    this.songs = new DoublyLinkedList<>();
    this.history = new LinkedStack<>();
    this.current = null;
    this.random = random;
  }

  /** @return the playlist name */
  public String getName() { return name; }

  /** @return number of songs */
  public int size() { return songs.size(); }

  /** @return true if there are no songs */
  public boolean isEmpty() { return songs.isEmpty(); }

  /** @return true if there is an edit that can be undone */
  public boolean canUndo() { return !history.isEmpty(); }

  // ---------- adding ----------

  /**
   * Adds a song to the front.
   *
   * @param song the song
   * @return false if a song with the same title already exists
  */
  public boolean addFirst(Media song) {
    return addAt(1, song);
  }

  /**
   * Adds a song to the back.
   *
   * @param song the song
   * @return false if a song with the same title already exists
  */
  public boolean addLast(Media song) {
    return addAt(songs.size() + 1, song);
  }

  /**
   * Adds a song so it ends up at the given 1-based position.
   *
   * @param position 1..size+1
   * @param song the song
   * @return false if a song with the same title already exists
   * @throws IllegalArgumentException if song is null or position is out of range
  */
  public boolean addAt(int position, Media song) {
    if (song == null) {
      throw new IllegalArgumentException("Song cannot be null");
    }
    if (position < 1 || position > songs.size() + 1) {
      throw new IllegalArgumentException(
        "Position must be between 1 and " + (songs.size() + 1));
    }
    if (findPosition(song.getTitle()) != -1) {
      return false;
    }
    rawInsert(position - 1, song);
    history.push(new AddAction(song, position - 1));
    return true;
  }

  // ---------- removing ----------

  /**
   * Removes the song with the given title (case-insensitive).
   *
   * @param title title to remove
   * @return the removed song, or null if not found
  */
  public Media removeByTitle(String title) {
    int pos = findPosition(title);
    if (pos == -1) {
      return null;
    }
    return removeAtIndex(pos - 1);
  }

  /**
   * Removes the song at a 1-based position.
   *
   * @param position 1..size
   * @return the removed song
   * @throws IllegalArgumentException if position is out of range
  */
  public Media removeAtPosition(int position) {
    if (position < 1 || position > songs.size()) {
      throw new IllegalArgumentException(
        "Position must be between 1 and " + songs.size());
    }
    return removeAtIndex(position - 1);
  }

  private Media removeAtIndex(int index) {
    Media removed = rawRemove(index);
    history.push(new RemoveAction(removed, index));
    return removed;
  }

  // ---------- navigation ----------

  /** @return the song now playing, or null if the playlist is empty */
  public Media getCurrent() {
    return current == null ? null : current.getData();
  }

  /**
   * Moves to the next song.
   *
   * @return the new current song, or null if empty or already at the end
   *         (the current song does not change in that case)
  */
  public Media next() {
    if (current == null || current.getNext() == null) {
      return null;
    }
    current = current.getNext();
    return current.getData();
  }

  /**
   * Moves to the previous song.
   *
   * @return the new current song, or null if empty or already at the start
  */
  public Media previous() {
    if (current == null || current.getPrev() == null) {
      return null;
    }
    current = current.getPrev();
    return current.getData();
  }

  // ---------- other operations ----------

  /**
   * Finds a song by title (case-insensitive).
   *
   * @param title title to look for
   * @return the 1-based position, or -1 if not found
  */
  public int findPosition(String title) {
    if (title == null) {
      return -1;
    }
    int i = 1;
    for (Node<Media> n = songs.getHead(); n != null; n = n.getNext()) {
      if (n.getData().getTitle().equalsIgnoreCase(title.trim())) {
        return i;
      }
      i++;
    }
    return -1;
  }

  /** Randomly rearranges the playlist. Can be undone. */
  public void shuffle() {
    if (songs.size() < 2) {
      return;
    }
    history.push(new ShuffleAction(snapshot()));
    songs.shuffle(random);
  }

  /**
   * Undoes the most recent edit (add, remove, or shuffle).
   *
   * @return description of what was undone, or null if nothing to undo
  */
  public String undo() {
    if (history.isEmpty()) {
      return null;
    }
    EditAction action = history.pop();
    action.undo(this);
    return action.describe();
  }

  /** @return total length of all songs (same unit as Media duration) */
  public int getTotalDuration() {
    int total = 0;
    for (Node<Media> n = songs.getHead(); n != null; n = n.getNext()) {
      total += n.getData().getDuration();
    }
    return total;
  }

  /**
   * Formats seconds as m:ss or h:mm:ss.
   *
   * @param totalSeconds seconds to format
   * @return formatted text
  */
  public static String formatDuration(int totalSeconds) {
    int h = totalSeconds / 3600;
    int m = (totalSeconds % 3600) / 60;
    int s = totalSeconds % 60;
    if (h > 0) {
      return String.format("%d:%02d:%02d", h, m, s);
    }
    return String.format("%d:%02d", m, s);
  }

  /**
   * Builds a numbered listing with the total duration. The current song
   * is marked with ">".
   *
   * @return the display text
  */
  public String display() {
    StringBuilder sb = new StringBuilder();
    sb.append("=== ").append(name).append(" ===\n");
    if (songs.isEmpty()) {
      sb.append("(playlist is empty)\n");
      return sb.toString();
    }
    int i = 1;
    for (Node<Media> n = songs.getHead(); n != null; n = n.getNext()) {
      sb.append(n == current ? "> " : "  ");
      sb.append(i).append(". ").append(n.getData().getTitle())
        .append(" (").append(formatDuration(n.getData().getDuration()))
        .append(")\n");
      i++;
    }
    sb.append("Songs: ").append(songs.size())
      .append(" | Total: ").append(formatDuration(getTotalDuration()))
      .append("\n");
    return sb.toString();
  }

  // ---------- package-private helpers used by EditAction subclasses ----------

  /** Inserts at a 0-based index WITHOUT recording history. */
  void rawInsert(int index, Media song) {
    songs.addAt(index, song);
    if (current == null) {
      current = songs.getHead();
    }
  }

  /** Removes at a 0-based index WITHOUT recording history; fixes the current pointer. */
  Media rawRemove(int index) {
    Node<Media> node = songs.getNode(index);
    if (node == current) {
      current = node.getNext() != null ? node.getNext() : node.getPrev();
    }
    return songs.removeAt(index);
  }

  /** Rebuilds the list in the given order WITHOUT recording history. */
  void rawRestoreOrder(Media[] order) {
    Media nowPlaying = getCurrent();
    songs.clear();
    current = null;
    for (Media s : order) {
      songs.addLast(s);
      if (s == nowPlaying) {
        current = songs.getTail();
      }
    }
    if (current == null) {
      current = songs.getHead();
    }
  }

  private Media[] snapshot() {
    Media[] arr = new Media[songs.size()];
    int i = 0;
    for (Node<Media> n = songs.getHead(); n != null; n = n.getNext()) {
      arr[i++] = n.getData();
    }
    return arr;
  }
} // end Playlist
