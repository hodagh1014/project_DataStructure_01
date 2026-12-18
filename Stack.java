public class Stack {
    LinkedList list;
    long currentWeight;
    int maxCount;
    long maxWeight;

    public Stack(int maxCount, long maxWeight) {
        list = new LinkedList();
        currentWeight = 0;
        this.maxCount = maxCount;
        this.maxWeight = maxWeight;
    }

    // Check capacity before PUSH - O(1)
    public String checkPush(WagonNode node) {
        if (node == null) {
            return "No wagon available.";
        }

        if (list.getSize() >= maxCount) {
            return "Stack count limit exceeded.";
        }

        if (currentWeight + node.weight > maxWeight) {
            return "Stack weight limit exceeded.";
        }

        return "OK";
    }

    // PUSH - O(1)
    public boolean push(WagonNode node) {
        if (!checkPush(node).equals("OK")) {
            return false;
        }

        list.addFirst(node);
        currentWeight += node.weight;
        return true;
    }

    // POP - O(1)
    public WagonNode pop() {
        WagonNode node = list.removeFirst();

        if (node != null) {
            currentWeight -= node.weight;
        }

        return node;
    }

    // PEEK - O(1)
    public WagonNode peek() {
        return list.head;
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    public int size() {
        return list.getSize();
    }

    public long getRemainingWeight() {
        return maxWeight - currentWeight;
    }

    public int getRemainingCount() {
        return maxCount - list.getSize();
    }
}