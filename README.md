# Last Station System

## Project Description
A Java-based station management system that uses manually implemented linked lists, queues, and stacks to manage wagons. The system also records station events and compresses the event report using Huffman coding.

## Data Structures
- **WagonNode:** Stores wagon ID, weight, and a reference to the next node.
- **LinkedList:** Manually implemented singly linked list.
- **Queue:** FIFO structure implemented using the linked list.
- **Stack:** LIFO structure implemented using the linked list, with maximum wagon-count and total-weight limits.
- **Station:** Manages input queue, output queue, stack, wagon IDs, and event history.
- **HuffmanNode:** Represents a node in the Huffman tree.
- **Huffman:** Builds the Huffman tree and performs encoding, decoding, and verification.

## Commands

| Command | Description |
|---|---|
| `ENQ <id> <weight>` | Add a wagon to the input queue |
| `PUSH` | Move the front wagon from input queue to stack |
| `POP` | Move the top wagon from stack to output queue |
| `BYPASS` | Move the front wagon directly to output queue |
| `DEQ` | Remove the front wagon from output queue |
| `FIND <id>` | Search for a wagon |
| `SHOW` | Display station status |
| `COMPRESS` | Compress the actual station event report |
| `COMPRESS SAMPLE <text>` | Test Huffman coding with a sample |
| `HELP` | Display available commands |
| `EXIT` | Close the station |

## Capacity Limits
The stack has two limits:
- Maximum number of wagons (`m`)
- Maximum total wagon weight (`W`)

A wagon that would exceed either limit remains in the input queue.

## Event Recording
Successful station operations are recorded using symbols A through E. Failed commands are recorded as F. Display, search, help, compression, and exit do not add new events.

## Huffman Compression
The Huffman module:
1. Counts the frequency of event symbols.
2. Builds a Huffman tree using the specified tie-breaking order.
3. Generates binary codes.
4. Encodes and decodes the report.
5. Verifies that the decoded report matches the original.
6. Calculates the compression ratio and reduction.

## Running the Project
Open the project folder in Visual Studio Code, run `Main.java`, enter the stack capacity values, and use the commands listed above.

## Testing
The project was tested with:
- Queue and stack operations.
- Stack count and weight limits.
- Duplicate wagon IDs.
- Empty-structure operations.
- Wagon search and station display.
- Huffman samples with multiple symbols, one symbol, and an empty report.
- Invalid Huffman input.
- Encoding, decoding, and verification.