
public class LinkedList {

    WagonNode head;
    WagonNode tail;
    int size;

    public LinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    // Add at beginning - O(1)
    public void addFirst(WagonNode node) {

        if (node == null) return;

        node.next = head;
        head = node;

        if (tail == null) {
            tail = node;
        }

        size++;
    }

    // Add at end - O(1)
    public void addLast(WagonNode node) {

        if (node == null) return;

        node.next = null;

        if (head == null) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            tail = node;
        }

        size++;
    }

    // Remove from beginning - O(1)
    public WagonNode removeFirst() {

        if (head == null) return null;

        WagonNode removed = head;
        head = head.next;

        if (head == null) {
            tail = null;
        }

        removed.next = null;
        size--;

        return removed;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int getSize() {
        return size;
    }
}
