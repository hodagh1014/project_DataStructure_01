
public class Stack {

    LinkedList list;
    int currentWeight;
    int maxCount;
    int maxWeight;

    public Stack(int maxCount, int maxWeight) {
        list = new LinkedList();
        currentWeight = 0;
        this.maxCount = maxCount;
        this.maxWeight = maxWeight;
    }

    // Check capacity before PUSH - O(1)
    public boolean canPush(WagonNode node) {

        if (node == null) return false;

        if (list.getSize() >= maxCount) return false;

        if (currentWeight + node.weight > maxWeight) {
            return false;
        }

        return true;
    }

    // PUSH - O(1)
    public boolean push(WagonNode node) {

        if (!canPush(node)) return false;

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
}

