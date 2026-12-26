import java.util.HashSet;
import java.util.Set;

public class WordStats {
    private final Set<String> uniqueWords = new HashSet<>();
    private String longestWord = null;
    private String shortestWord = null;
    private long totalWordCount = 0;
    private long totalLengthSum = 0;

    public synchronized void merge(Set<String> localUniqueWords, String localLongest, String localShortest, long localCount, long localLengthSum) {
        if (localUniqueWords != null) {
            uniqueWords.addAll(localUniqueWords);
        }

        totalWordCount += localCount;
        totalLengthSum += localLengthSum;

        if (localLongest != null && (longestWord == null || localLongest.length() > longestWord.length())) {
            longestWord = localLongest;
        }

        if (localShortest != null && (shortestWord == null || localShortest.length() < shortestWord.length())) {
            shortestWord = localShortest;
        }
    }

    public synchronized int getUniqueWordsCount() {
        return uniqueWords.size();
    }

    public synchronized String getLongestWord() {
        return longestWord != null ? longestWord : "";
    }

    public synchronized String getShortestWord() {
        return shortestWord != null ? shortestWord : "";
    }

    public synchronized double getAverageWordLength() {
        if (totalWordCount == 0) {
            return 0.0;
        }
        return (double) totalLengthSum / totalWordCount;
    }
}