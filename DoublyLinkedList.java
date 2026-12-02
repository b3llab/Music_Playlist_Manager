/**
* Project: Music Playlist Manager
* Team: Bella Burks, Quanterian Hill, Nyah Chambers
* Course: Data Structures
* Date: December 2, 2026
*/

import java.util.ArrayList;
import java.util.Collections;
import java.util.NoSuchElementException;
import java.util.Random;

/**
 * A generic doubly linked list built from scratch. Handles insertion,
 * deletion, searching, and traversal. Every node has next and prev
 * pointers, so moving forward or backward is O(1) per step.
 *
 * @param <T> element type
 */
public class DoublyLinkedList<T> {
  private Node<T> head;
  private Node<T> tail;
  private int size;

  /** Creates an empty list. */
  public DoublyLinkedList() {
    head = null;
    tail = null;
    size = 0;
  }

  /** @return number of elements */
  public int size() { return size; }

  /** @return true if the list has no elements */
  public boolean isEmpty() { return size == 0; }

  /** @return the first node, or null if empty */
  public Node<T> getHead() { return head; }

  /** @return the last node, or null if empty */
  public Node<T> getTail() { return tail; }

  /**
   * Adds an element at the front. O(1).
   *
   * @param data element to add
   */
  public void addFirst(T data) {
    Node<T> n = new Node<>(data);
    if (head == null) {
      head = n;
      tail = n;
    } else {
      n.setNext(head);
      head.setPrev(n);
      head = n;
    }
    size++;
  } // end addFirst

  /**
   * Adds an element at the back. O(1).
   *
   * @param data element to add
   */
  public void addLast(T data) {
    Node<T> n = new Node<>(data);
    if (tail == null) {
      head = n;
      tail = n;
    } else {
      n.setPrev(tail);
      tail.setNext(n);
      tail = n;
    }
    size++;
  } // end addLast

  /**
   * Inserts an element so it ends up at the given 0-based index.
   *
   * @param index 0..size (size means append)
   * @param data element to add
   * @throws IndexOutOfBoundsException if index is invalid
   */
  public void addAt(int index, T data) {
    if (index < 0 || index > size) {
      throw new IndexOutOfBoundsException("Index " + index + ", size " + size);
    }
    if (index == 0) {
      addFirst(data);
    } else if (index == size) {
      addLast(data);
    } else {
      Node<T> at = getNode(index);
      Node<T> before = at.getPrev();
      Node<T> n = new Node<>(data);
      n.setPrev(before);
      n.setNext(at);
      before.setNext(n);
      at.setPrev(n);
      size++;
    }
  } // end addAt

  /**
   * Removes and returns the first element.
   *
   * @return the removed element
   * @throws NoSuchElementException if empty
   */
  public T removeFirst() {
    if (head == null) {
      throw new NoSuchElementException("List is empty");
    } 
    T data = head.getData();
    head = head.getNext();
    if (head == null) {
      tail = null;
    } else {
      head.setPrev(null);
    }
    size--;
    return data;
  } // end removeFirst

  /**
   * Removes and returns the last element.
   *
   * @return the removed element
   * @throws NoSuchElementException if empty
   */
  public T removeLast() {
    if (tail == null) {
      throw new NoSuchElementException("List is empty");
    }
    T data = tail.getData();
    tail = tail.getPrev();
    if (tail == null) {
      head = null;
    } else {
      tail.setNext(null);
    }
    size--;
    return data;
  } // end removeLast

  /**
   * Removes the element at a 0-based index.
   *
   * @param index 0..size-1
   * @return the removed element
   * @throws IndexOutOfBoundsException if index is invalid
  */
  public T removeAt(int index) {
    if (index < 0 || index >= size) {
      throw new IndexOutOfBoundsException("Index " + index + ", size " + size);
    }
    if (index == 0) {
      return removeFirst();
    }
    if (index == size - 1) {
      return removeLast();
    }
    Node<T> n = getNode(index);
    n.getPrev().setNext(n.getNext());
    n.getNext().setPrev(n.getPrev());
    size--;
    return n.getData();
  } // end removeAt

  /**
   * Removes the first element equal to the given value.
   *
   * @param value element to remove
   * @return true if something was removed
  */
  public boolean removeValue(T value) {
    int idx = indexOf(value);
    if (idx == -1) {
      return false;
    }
    removeAt(idx);
    return true;
  } // end removeValue

  /**
   * Returns the node at a 0-based index, walking from whichever end is closer.
   *
   * @param index 0..size-1
   * @return the node
   * @throws IndexOutOfBoundsException if index is invalid
  */
  public Node<T> getNode(int index) {
    if (index < 0 || index >= size) {
      throw new IndexOutOfBoundsException("Index " + index + ", size " + size);
    }
    Node<T> cur;
    if (index < size / 2) {
      cur = head;
      for (int i = 0; i < index; i++) {
        cur = cur.getNext();
      }
    } else {
      cur = tail;
      for (int i = size - 1; i > index; i--) {
        cur = cur.getPrev();
      }
    }
    return cur;
  } // end getNode

  /**
   * Returns the element at a 0-based index.
   *
   * @param index 0..size-1
   * @return the element
  */
  public T get(int index) {
    return getNode(index).getData();
  } // end get

  /**
   * Finds the 0-based index of the first element equal to the value.
   *
   * @param value element to look for
   * @return index, or -1 if absent
  */
  public int indexOf(T value) {
    int i = 0;
    for (Node<T> cur = head; cur != null; cur = cur.getNext()) {
      if (cur.getData().equals(value)) {
        return i;
      }
      i++;
    }
    return -1;
  } // end indexOf

  /**
   * Checks whether an element equal to the value is stored.
   *
   * @param value element to look for
   * @return true if found
  */
  public boolean contains(T value) {
    return indexOf(value) != -1;
  } // end contains

  /**
   * Randomly rearranges the nodes by collecting them in a temporary
   * ArrayList buffer, shuffling the buffer, and re-linking every node in
   * the new order. Node objects are reused, so outside references to nodes
   * stay valid.
   *
   * @param rnd source of randomness
  */
  public void shuffle(Random rnd) {
    if (size < 2) {
      return;
    }
    ArrayList<Node<T>> buffer = new ArrayList<>();
    for (Node<T> cur = head; cur != null; cur = cur.getNext()) {
      buffer.add(cur);
    }
    Collections.shuffle(buffer, rnd);
    for (int i = 0; i < buffer.size(); i++) {
      Node<T> n = buffer.get(i);
      n.setPrev(i == 0 ? null : buffer.get(i - 1));
      n.setNext(i == buffer.size() - 1 ? null : buffer.get(i + 1));
    }
    head = buffer.get(0);
    tail = buffer.get(buffer.size() - 1);
  }

  /** Removes all elements. */
  public void clear() {
    head = null;
    tail = null;
    size = 0;
  }

  /**
   * Returns a string representaion of the doubly linked list.
   * Bidirectional arrows represent the links between nodes.
   *
   * @return a string displaying all elements in the list
  */
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder("[");
    for (Node<T> cur = head; cur != null; cur = cur.getNext()) {
      sb.append(cur.getData());
      if (cur.getNext() != null) {
        sb.append(" <-> ");
      }
    }
    return sb.append("]").toString();
  } // end toString
} // end DoublyLinkedList
