
public class Huffman {

    HuffmanNode root;

    int[] frequencies;
    int nextOrder;

    public Huffman(String report) {

        root = null;
        frequencies = new int[6];
        nextOrder = 0;

        countFrequencies(report);
        buildTree();
    }

    // Count the frequency of A to F - O(n)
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

    // Build the Huffman tree - O(k^2)
    private void buildTree() {

        HuffmanNode[] forest = new HuffmanNode[11];

        int count = 0;

        // Create the initial trees in alphabetical order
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
                    "Merge: " + first.frequency
                    + " + " + second.frequency
                    + " = " + sum
            );

            forest[count] = parent;
            count++;

            System.out.println(
                    "Remaining trees: " + count
            );
        }

        if (count == 1) {
            root = forest[0];
        }
    }

    // Find the tree with the smallest frequency
    // Tie-break: smaller creation order wins
    private int findMinimum(HuffmanNode[] forest, int count) {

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

    // Remove one tree from the forest - O(k)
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
}
