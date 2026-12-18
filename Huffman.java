
public class Huffman {

    // Root of the Huffman tree
    HuffmanNode root;

    // Frequencies of events A, B, C, D, E, F
    int[] frequencies;

    // Order number for each created node
    int nextOrder;

    // Huffman code of each event
    String[] codes;


    // Constructor
    public Huffman(String report) {

        root = null;
        frequencies = new int[6];
        nextOrder = 0;
        codes = new String[6];

        countFrequencies(report);
        buildTree();
        buildCodes();
    }


    // Count the frequency of each event
    private void countFrequencies(String report) {

        for (int i = 0; i < report.length(); i++) {

            char symbol = report.charAt(i);

            if (symbol < 'A' || symbol > 'F') {
                throw new IllegalArgumentException(
                        "Invalid event symbol: " + symbol);
            }

            frequencies[symbol - 'A']++;
        }
    }


    // Build the Huffman tree
    private void buildTree() {

        HuffmanNode[] forest = new HuffmanNode[11];

        int count = 0;

        // Create initial trees in alphabetical order
        for (int i = 0; i < 6; i++) {

            if (frequencies[i] > 0) {

                char symbol = (char) ('A' + i);

                forest[count] = new HuffmanNode(
                        symbol,
                        frequencies[i],
                        nextOrder
                );

                count++;
                nextOrder++;
            }
        }

        // Merge trees until only one tree remains
        while (count > 1) {

            int firstIndex = findMinimum(forest, count);

            HuffmanNode first = removeAt(
                    forest, firstIndex, count
            );

            count--;

            int secondIndex = findMinimum(forest, count);

            HuffmanNode second = removeAt(
                    forest, secondIndex, count
            );

            count--;

            int sum = first.frequency + second.frequency;

            HuffmanNode parent = new HuffmanNode(
                    sum,
                    first,
                    second,
                    nextOrder
            );

            nextOrder++;

            System.out.println(
                    "Merge: " + describeTree(first)
                    + " (" + first.frequency + ") + "
                    + describeTree(second)
                    + " (" + second.frequency + ") = "
                    + sum
            );

            forest[count] = parent;
            count++;

            System.out.println("Remaining trees: " + count);
        }

        if (count == 1) {
            root = forest[0];
        }
    }


    // Find the tree with the smallest frequency
    private int findMinimum(
            HuffmanNode[] forest, int count) {

        int minIndex = 0;

        for (int i = 1; i < count; i++) {

            if (forest[i].frequency < forest[minIndex].frequency) {

                minIndex = i;

            } else if (
                    forest[i].frequency == forest[minIndex].frequency
                    && forest[i].order < forest[minIndex].order
            ) {

                minIndex = i;
            }
        }

        return minIndex;
    }


    // Remove one tree from the forest
    private HuffmanNode removeAt(
            HuffmanNode[] forest,
            int index,
            int count) {

        HuffmanNode removed = forest[index];

        for (int i = index; i < count - 1; i++) {
            forest[i] = forest[i + 1];
        }

        forest[count - 1] = null;

        return removed;
    }


    // Describe a tree using its symbols
    private String describeTree(HuffmanNode node) {

        if (node == null) {
            return "";
        }

        if (node.isLeaf()) {
            return String.valueOf(node.symbol);
        }

        return "(" + describeTree(node.left)
                + "+" + describeTree(node.right) + ")";
    }


    // Generate Huffman codes
    private void buildCodes() {

        if (root == null) {
            return;
        }

        // Special case: only one symbol
        if (root.isLeaf()) {
            codes[root.symbol - 'A'] = "0";
            return;
        }

        generateCodes(root, "");
    }


    // Traverse the tree and generate codes
    private void generateCodes(HuffmanNode node, String path) {

        if (node == null) {
            return;
        }

        if (node.isLeaf()) {
            codes[node.symbol - 'A'] = path;
            return;
        }

        // Left = 0
        generateCodes(node.left, path + "0");

        // Right = 1
        generateCodes(node.right, path + "1");
    }


    // Display Huffman codes
    public void printCodes() {

        System.out.println("\nHuffman Codes:");

        for (int i = 0; i < 6; i++) {

            if (codes[i] != null) {

                char symbol = (char) ('A' + i);

                System.out.println(
                        symbol + " : " + codes[i]
                );
            }
        }
    }


    // Print the final Huffman tree
    public void printTree() {

        System.out.println("\nHuffman Tree:");

        if (root == null) {
            System.out.println("Empty tree.");
            return;
        }

        printTreeRecursive(root, "");
    }


    // Print each node recursively
    private void printTreeRecursive(
            HuffmanNode node, String indent) {

        if (node == null) {
            return;
        }

        if (node.isLeaf()) {

            System.out.println(
                    indent + node.symbol
                    + " (" + node.frequency + ")"
            );

        } else {

            System.out.println(
                    indent + "* (" + node.frequency + ")"
            );
        }

        printTreeRecursive(node.left, indent + "  L--");
        printTreeRecursive(node.right, indent + "  R--");
    }


    // Encode the event report
    public String encode(String report) {

        if (root == null) {

            if (report.isEmpty()) {
                return "";
            }

            throw new IllegalArgumentException(
                    "There is no Huffman tree."
            );
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < report.length(); i++) {

            char symbol = report.charAt(i);

            if (symbol < 'A' || symbol > 'F'
                    || codes[symbol - 'A'] == null) {

                throw new IllegalArgumentException(
                        "Invalid event symbol."
                );
            }

            result.append(codes[symbol - 'A']);
        }

        return result.toString();
    }


    // Decode the compressed bit string
    public String decode(String bits) {

        if (root == null) {

            if (bits.isEmpty()) {
                return "";
            }

            throw new IllegalArgumentException(
                    "There is no Huffman tree."
            );
        }

        StringBuilder result = new StringBuilder();

        // Special case: only one symbol
        if (root.isLeaf()) {

            for (int i = 0; i < bits.length(); i++) {

                if (bits.charAt(i) != '0') {
                    throw new IllegalArgumentException(
                            "Invalid bit for single-symbol tree."
                    );
                }

                result.append(root.symbol);
            }

            return result.toString();
        }

        HuffmanNode current = root;

        for (int i = 0; i < bits.length(); i++) {

            char bit = bits.charAt(i);

            if (bit == '0') {

                current = current.left;

            } else if (bit == '1') {

                current = current.right;

            } else {

                throw new IllegalArgumentException(
                        "Invalid bit."
                );
            }

            if (current.isLeaf()) {

                result.append(current.symbol);

                current = root;
            }
        }

        if (current != root) {

            throw new IllegalArgumentException(
                    "Incomplete bit sequence."
            );
        }

        return result.toString();
    }


    // Verify that decoding restores the original report
    public boolean verify(String original, String encoded) {

        String decoded = decode(encoded);

        return original.equals(decoded);
    }


    // Display compression statistics
    public void printCompressionStats(
            String original, String encoded) {

        int L = original.length();
        int B = encoded.length();

        System.out.println("\nCompression Statistics:");

        System.out.println("Original length: " + L);
        System.out.println("Encoded length: " + B);

        if (L == 0) {

            System.out.println(
                    "Compression ratio: Not calculable."
            );

            System.out.println(
                    "Reduction: Not calculable."
            );

            return;
        }

        double ratio = (double) B / (3.0 * L);

        double reduction = 100.0 * (1.0 - ratio);

        System.out.println("Compression ratio: " + ratio);
        System.out.println("Reduction: " + reduction + "%");
    }

}
