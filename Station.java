
import java.util.HashSet;

public class Station {

    Queue inputQueue;
    Queue outputQueue;
    Stack siding;

    HashSet<Integer> usedIds;

    StringBuilder events;

    public Station(int m, int W) {

        inputQueue = new Queue();
        outputQueue = new Queue();

        siding = new Stack(m, W);

        usedIds = new HashSet<>();
        events = new StringBuilder();
    }

    // ENQ - O(1) average
    public boolean enqueue(int id, int weight) {

        if (id <= 0 || weight <= 0) {
            return false;
        }

        if (usedIds.contains(id)) {
            return false;
        }

        WagonNode node = new WagonNode(id, weight);

        inputQueue.enqueue(node);
        usedIds.add(id);

        events.append("A");

        return true;
    }

    // PUSH - O(1)
    public boolean push() {

        WagonNode node = inputQueue.front();

        if (node == null) {
            return false;
        }

        if (!siding.canPush(node)) {
            return false;
        }

        node = inputQueue.dequeue();
        siding.push(node);

        events.append("B");

        return true;
    }

    // POP - O(1)
    public boolean pop() {

        if (siding.isEmpty()) {
            return false;
        }

        WagonNode node = siding.pop();

        outputQueue.enqueue(node);

        events.append("C");

        return true;
    }

    // BYPASS - O(1)
    public boolean bypass() {

        if (inputQueue.isEmpty()) {
            return false;
        }

        WagonNode node = inputQueue.dequeue();

        outputQueue.enqueue(node);

        events.append("D");

        return true;
    }

    // DEQ - O(1)
    public boolean dequeue() {

        WagonNode node = outputQueue.dequeue();

        if (node == null) {
            return false;
        }

        // The removed node is no longer referenced
        events.append("E");

        return true;
    }
}
