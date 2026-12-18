
public class HuffmanNode {

    char symbol;
    int frequency;

    HuffmanNode left;
    HuffmanNode right;

    int order;

    public HuffmanNode(char symbol, int frequency, int order) {
        this.symbol = symbol;
        this.frequency = frequency;
        this.order = order;

        left = null;
        right = null;
    }

    // Constructor for internal nodes
    public HuffmanNode(
            int frequency,
            HuffmanNode left,
            HuffmanNode right,
            int order) {

        this.symbol = '\0';
        this.frequency = frequency;
        this.left = left;
        this.right = right;
        this.order = order;
    }

    public boolean isLeaf() {
        return left == null && right == null;
    }
}
