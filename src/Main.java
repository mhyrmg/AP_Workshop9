import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        File assetsDir = new File("assets");
        File[] files = assetsDir.listFiles(file -> file.isFile() && file.getName().endsWith(".txt"));

        if (files == null || files.length == 0) {
            System.err.println("No .txt files found in the 'assets' directory.");
            return;
        }

        WordStats stats = new WordStats();
        List<Thread> threads = new ArrayList<>();

        long startTime = System.currentTimeMillis();

        for (File file : files) {
            Thread thread = new Thread(new FileAnalyzerTask(file, stats));
            threads.add(thread);
            thread.start();
        }

        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println("Main thread was interrupted while waiting.");
            }
        }

        long elapsedTime = System.currentTimeMillis() - startTime;
        System.out.println("Analyzed " + files.length + " files in " + elapsedTime + " ms.\n");

        showMenu(stats);
    }

    private static void showMenu(WordStats stats) {
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("Word Analyzer Project");
                System.out.println("AP Lab Workshop 9");
                System.out.println("1) Words Count");
                System.out.println("2) Longest word and its length");
                System.out.println("3) Shortest word and its length");
                System.out.println("4) All words length average");
                System.out.println("0) Exit");
                System.out.print("Please input the criteria number: ");

                if (!scanner.hasNextInt()) {
                    System.out.println("Invalid input! Please enter a number.\n");
                    scanner.next();
                    continue;
                }

                int choice = scanner.nextInt();
                System.out.println();

                switch (choice) {
                    case 1:
                        System.out.println("Unique Words Count: " + stats.getUniqueWordsCount());
                        break;
                    case 2:
                        String longest = stats.getLongestWord();
                        System.out.println("Longest Word: " + longest + " (Length: " + longest.length() + ")");
                        break;
                    case 3:
                        String shortest = stats.getShortestWord();
                        System.out.println("Shortest Word: " + shortest + " (Length: " + shortest.length() + ")");
                        break;
                    case 4:
                        System.out.printf("All Words Length Average: %.2f%n", stats.getAverageWordLength());
                        break;
                    case 0:
                        System.out.println("Exiting...");
                        return;
                    default:
                        System.out.println("Invalid option! Please choose between 0 and 4.");
                }
                System.out.println();
            }
        }
    }
}