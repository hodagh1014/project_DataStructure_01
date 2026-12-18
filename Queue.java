
public class Queue {

    LinkedList list;

    public Queue() {
        list = new LinkedList();
    }

    // ENQUEUE - O(1)
    public void enqueue(WagonNode node) {
        list.addLast(node);
    }

    // DEQUEUE - O(1)
    public WagonNode dequeue() {
        return list.removeFirst();
    }

    // FRONT - O(1)
    public WagonNode front() {
        return list.head;
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public int size() {
        return list.getSize();
    }
}
