/**
* Project: Music Playlist Manager
* Team: Bella Burks, Quanterian Hill, Nyah Chambers
* Course: Data Structures
* Date: December 2, 2026
*/

import java.util.EmptyStackException;

/**
 * A generic LIFO stack built from scratch on linked nodes. push, pop and
 * peek are all O(1). Used for the playlist's undo history.
 *
 * @param <T> element type
 * @author Quanterian Hill
*/
public class LinkedStack<T> {
  private Node<T> top;
  private int size;

  /** Creates an empty stack. */
  public LinkedStack() {
    top = null;
    size = 0;
  }

  /**
   * Pushes an element onto the top.
   *
   * @param data element to push
  */
  public void push(T data) {
    Node<T> n = new Node<>(data);
    n.setNext(top);
    top = n;
    size++;
  }

  /**
   * Removes and returns the top element.
   *
   * @return the top element
   * @throws EmptyStackException if empty
  */
  public T pop() {
    if (top == null) {
      throw new EmptyStackException();
    }
    T data = top.getData();
    top = top.getNext();
    size--;
    return data;
  }

  /**
   * Returns the top element without removing it.
   *
   * @return the top element
   * @throws EmptyStackException if empty
  */
  public T peek() {
    if (top == null) {
      throw new EmptyStackException();
    }
    return top.getData();
  }

  /** 
   * Checks if stack contains any elements
   * 
   * @return true if the stack has no elements 
  */
  public boolean isEmpty() { return top == null; }

  /** 
   * Returns the number of elements in the stack.
   * 
   * @return number of elements 
  */
  public int size() { return size; }

  /** Removes all elements. */
  public void clear() {
    top = null;
    size = 0;
  }
} // end LinkedStack
