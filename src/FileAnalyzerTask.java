import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

public class FileAnalyzerTask implements Runnable {
    private final File file;
    private final WordStats sharedStats;

    public FileAnalyzerTask(File file, WordStats sharedStats) {
        this.file = file;
        this.sharedStats = sharedStats;
    }

    @Override
    public void run() {
        Set<String> localUniqueWords = new HashSet<>();
        String localLongest = null;
        String localShortest = null;
        long localCount = 0;
        long localLengthSum = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String word = line.trim();
                if (word.isEmpty()) {
                    continue;
                }

                localUniqueWords.add(word);
                localCount++;
                localLengthSum += word.length();

                if (localLongest == null || word.length() > localLongest.length()) {
                    localLongest = word;
                }

                if (localShortest == null || word.length() < localShortest.length()) {
                    localShortest = word;
                }
            }

            sharedStats.merge(localUniqueWords, localLongest, localShortest, localCount, localLengthSum);
        } catch (IOException e) {
            System.err.println("Error reading file " + file.getName() + ": " + e.getMessage());
        }
    }
}