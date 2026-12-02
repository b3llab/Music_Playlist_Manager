/**
* Project: Music Playlist Manager
* Team: Bella Burks, Quanterian Hill, Nyah Chambers
* Course: Data Structures
* Date: December 2, 2026
*/

/**
 * Represents one node in a linked structure. Stores one element and
 * references the next and previous nodes. Used by DoublyLinkedList
 * (next and prev) and LinkedStack (next only).
 *
 * @param <T> element type
 * @author Quanterian Hill
*/
public class Node<T> {
  private T data;
  private Node<T> next;
  private Node<T> prev;

  /**
   * Creates an unlinked node.
   *
   * @param data the element to store
  */
  public Node(T data) {
    this.data = data;
  }

  /** @return the stored element */
  public T getData() { return data; }

  /** @param data the new element */
  public void setData(T data) { this.data = data; }

  /** @return the next node, or null */
  public Node<T> getNext() { return next; }

  /** @param next the new next node */
  public void setNext(Node<T> next) { this.next = next; }

  /** @return the previous node, or null */
  public Node<T> getPrev() { return prev; }

  /** @param prev the new previous node */
  public void setPrev(Node<T> prev) { this.prev = prev; }
} // end Node
