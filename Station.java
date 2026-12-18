import java.util.HashSet;

public class Station {

    Queue inputQueue;
    Queue outputQueue;
    Stack siding;

    HashSet<Integer> usedIds;
    StringBuilder events;

    String lastMessage;

    public Station(int m, long W) {
        inputQueue = new Queue();
        outputQueue = new Queue();
        siding = new Stack(m, W);

        usedIds = new HashSet<>();
        events = new StringBuilder();

        lastMessage = "Station is ready.";
    }

    // ENQ - O(1) average
    public boolean enqueue(int id, int weight) {

        if (id <= 0 || weight <= 0) {
            return fail("ID and weight must be positive.");
        }

        if (usedIds.contains(id)) {
            return fail("This ID has already been used.");
        }

        WagonNode node = new WagonNode(id, weight);

        inputQueue.enqueue(node);
        usedIds.add(id);

        events.append("A");
        lastMessage = "Wagon added to input queue.";

        return true;
    }

    // PUSH - O(1)
    public boolean push() {

        WagonNode node = inputQueue.front();

        if (node == null) {
            return fail("Input queue is empty.");
        }

        String check = siding.checkPush(node);

        if (!check.equals("OK")) {
            return fail(check);
        }

        node = inputQueue.dequeue();
        siding.push(node);

        events.append("B");
        lastMessage = "Wagon moved to stack.";

        return true;
    }

    // POP - O(1)
    public boolean pop() {

        if (siding.isEmpty()) {
            return fail("Stack is empty.");
        }

        WagonNode node = siding.pop();
        outputQueue.enqueue(node);

        events.append("C");
        lastMessage = "Wagon moved from stack to output queue.";

        return true;
    }

    // BYPASS - O(1)
    public boolean bypass() {

        if (inputQueue.isEmpty()) {
            return fail("Input queue is empty.");
        }

        WagonNode node = inputQueue.dequeue();
        outputQueue.enqueue(node);

        events.append("D");
        lastMessage = "Wagon bypassed the stack.";

        return true;
    }

    // DEQ - O(1)
    public boolean dequeue() {

        WagonNode node = outputQueue.dequeue();

        if (node == null) {
            return fail("Output queue is empty.");
        }

        int removedId = node.id;

        // The node is detached from the queue.
        // Java garbage collector can reclaim it.

        events.append("E");
        lastMessage = "Wagon " + removedId + " left the station.";

        return true;
    }

    // FIND - O(n)
    public String find(int id) {

        int index = 1;

        WagonNode current = inputQueue.list.head;

        while (current != null) {

            if (current.id == id) {
                return "Found in INPUT QUEUE | Position: "
                        + index + " | Weight: " + current.weight;
            }

            current = current.next;
            index++;
        }

        index = 1;
        current = siding.list.head;

        while (current != null) {

            if (current.id == id) {
                return "Found in STACK | Position: "
                        + index + " | Weight: " + current.weight;
            }

            current = current.next;
            index++;
        }

        index = 1;
        current = outputQueue.list.head;

        while (current != null) {

            if (current.id == id) {
                return "Found in OUTPUT QUEUE | Position: "
                        + index + " | Weight: " + current.weight;
            }

            current = current.next;
            index++;
        }

        return "Wagon not found.";
    }

    // DISPLAY - O(n)
    
    public String display() {

       StringBuilder result = new StringBuilder();

       result.append("\n========== STATION STATUS ==========\n");

       result.append("INPUT QUEUE (front -> rear): ");
       result.append(showQueue(inputQueue));

       result.append("\nInput queue count: ")
          .append(inputQueue.size());

       result.append("\nSTACK (top -> bottom): ");
       result.append(showStack());

       result.append("\nStack count: ")
          .append(siding.size())
          .append(" / ")
          .append(siding.maxCount);

       result.append("\nStack weight: ")
          .append(siding.currentWeight)
          .append(" / ")
          .append(siding.maxWeight);

       result.append("\nRemaining count capacity: ")
          .append(siding.getRemainingCount());

       result.append("\nRemaining weight capacity: ")
          .append(siding.getRemainingWeight());

       result.append("\nOUTPUT QUEUE (front -> rear): ");
       result.append(showQueue(outputQueue));

       result.append("\nOutput queue count: ")
          .append(outputQueue.size());

       result.append("\n====================================");

       return result.toString();
    }

    private String showQueue(Queue queue) {

        StringBuilder result = new StringBuilder();

        WagonNode current = queue.list.head;

        if (current == null) {
            return "[Empty]";
        }

        while (current != null) {

            result.append("[ID:")
                  .append(current.id)
                  .append(", W:")
                  .append(current.weight)
                  .append("]");

            if (current.next != null) {
                result.append(" -> ");
            }

            current = current.next;
        }

        return result.toString();
    }

    private String showStack() {

        StringBuilder result = new StringBuilder();

        WagonNode current = siding.list.head;

        if (current == null) {
            return "[Empty]";
        }

        while (current != null) {

            result.append("[ID:")
                  .append(current.id)
                  .append(", W:")
                  .append(current.weight)
                  .append("]");

            if (current.next != null) {
                result.append(" -> ");
            }

            current = current.next;
        }

        return result.toString();
    }

    // Record one failed command - O(1)
    public boolean fail(String message) {

        events.append("F");
        lastMessage = "ERROR: " + message;

        return false;
    }

    // EXIT - O(n)
    public void clear() {

        while (!inputQueue.isEmpty()) {
            inputQueue.dequeue();
        }

        while (!outputQueue.isEmpty()) {
            outputQueue.dequeue();
        }

        while (!siding.isEmpty()) {
            siding.pop();
        }

        lastMessage = "All station structures cleared.";
    }

    public String getEvents() {
        return events.toString();
    }

    public String getLastMessage() {
        return lastMessage;
    }
}