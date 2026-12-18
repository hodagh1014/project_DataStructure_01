
import java.util.Scanner;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int m;
        long W;

        // Read stack limits
        while (true) {

            System.out.print("Enter maximum wagon count (m): ");
            String countInput = scanner.nextLine().trim();

            System.out.print("Enter maximum total weight (W): ");
            String weightInput = scanner.nextLine().trim();

            try {
                m = Integer.parseInt(countInput);
                W = Long.parseLong(weightInput);

                if (m > 0 && W > 0) {
                    break;
                }

                System.out.println("ERROR: Both limits must be positive.");

            } catch (NumberFormatException e) {
                System.out.println("ERROR: Please enter valid integers.");
            }
        }

        Station station = new Station(m, W);

        boolean running = true;

        System.out.println("\n==================================");
        System.out.println("       LAST STATION SYSTEM");
        System.out.println("==================================");

        printHelp();

        while (running) {

            System.out.println("\n" + station.display());
            System.out.println("\nLast message: " + station.getLastMessage());

            System.out.print("\nStation> ");

            String line = scanner.nextLine().trim();

            if (line.isEmpty()) {
                station.fail("Empty command.");
                continue;
            }

            String[] parts = line.split("\\s+");

            String command = parts[0].toUpperCase(Locale.ROOT);

            try {

                switch (command) {

                    case "ENQ":

                        if (parts.length != 3) {
                            station.fail("Syntax: ENQ <id> <weight>");
                            break;
                        }

                        int id = Integer.parseInt(parts[1]);
                        int weight = Integer.parseInt(parts[2]);

                        station.enqueue(id, weight);
                        break;

                    case "PUSH":

                        if (parts.length != 1) {
                            station.fail("PUSH takes no arguments.");
                            break;
                        }

                        station.push();
                        break;

                    case "POP":

                        if (parts.length != 1) {
                            station.fail("POP takes no arguments.");
                            break;
                        }

                        station.pop();
                        break;

                    case "BYPASS":

                        if (parts.length != 1) {
                            station.fail("BYPASS takes no arguments.");
                            break;
                        }

                        station.bypass();
                        break;

                    case "DEQ":

                        if (parts.length != 1) {
                            station.fail("DEQ takes no arguments.");
                            break;
                        }

                        station.dequeue();
                        break;

                    case "FIND":

                        if (parts.length != 2) {
                            station.fail("Syntax: FIND <id>");
                            break;
                        }

                        int searchId = Integer.parseInt(parts[1]);

                        if (searchId <= 0) {
                            station.fail("ID must be positive.");
                        } else {
                            System.out.println(station.find(searchId));
                        }

                        break;

                    case "SHOW":

                        if (parts.length != 1) {
                            station.fail("SHOW takes no arguments.");
                            break;
                        }
                        break;

                    case "HELP":

                        if (parts.length != 1) {
                            station.fail("HELP takes no arguments.");
                            break;
                        }

                        printHelp();
                        break;

                    case "COMPRESS":

                        if (parts.length == 1) {

                            String report = station.getEvents();

                            try {
                                compressReport(report);
                            } catch (IllegalArgumentException e) {
                                System.out.println("ERROR: " + e.getMessage());
                            }

                        } else if (parts.length == 3
                                && parts[1].equalsIgnoreCase("SAMPLE")) {

                            String sample = parts[2];

                            try {
                                compressReport(sample);
                            } catch (IllegalArgumentException e) {
                                System.out.println("ERROR: " + e.getMessage());
                            }

                        } else {

                            station.fail(
                                    "Syntax: COMPRESS or COMPRESS SAMPLE <text>"
                            );
                        }

                        break;

                    case "EXIT":

                        if (parts.length != 1) {
                            station.fail("EXIT takes no arguments.");
                            break;
                        }

                        station.clear();
                        running = false;

                        System.out.println("Station closed successfully.");
                        break;

                    default:

                        station.fail("Unknown command: " + command);
                        break;
                }

            } catch (NumberFormatException e) {

                station.fail("ID and weight must be valid integers.");

            } catch (IllegalArgumentException e) {

                station.fail(e.getMessage());
            }
        }

        scanner.close();
    }


    // Compress and display a report
    public static void compressReport(String report) {

        System.out.println("\nOriginal report: " + report);

        Huffman huffman = new Huffman(report);

        huffman.printTree();

        huffman.printCodes();

        String encoded = huffman.encode(report);

        String decoded = huffman.decode(encoded);

        System.out.println("\nEncoded: " + encoded);

        System.out.println("Decoded: " + decoded);

        System.out.println(
                "Verification: " + huffman.verify(report, encoded)
        );

        huffman.printCompressionStats(report, encoded);
    }


    // Display available commands
    public static void printHelp() {

        System.out.println("\n---------- COMMANDS ----------");
        System.out.println("ENQ <id> <weight> : Add a wagon");
        System.out.println("PUSH              : Move input to stack");
        System.out.println("POP               : Move stack to output");
        System.out.println("BYPASS            : Move input directly to output");
        System.out.println("DEQ               : Remove output wagon");
        System.out.println("FIND <id>         : Search for a wagon");
        System.out.println("SHOW              : Display station status");
        System.out.println("COMPRESS          : Compress station events");
        System.out.println("COMPRESS SAMPLE <text> : Test Huffman with sample");
        System.out.println("HELP              : Show commands");
        System.out.println("EXIT              : Close the station");
        System.out.println("------------------------------");
    }
}
