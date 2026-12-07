
package furthercollections;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Unique Word counter using a HashMap.
 */
public class WordCounter {

    private final Map<String, Integer> wordMap = new HashMap<>();

    /**
     * Adds the given word to the occurrence count map.
     */
    private void addWord(String word) {
        if (word == null || word.isEmpty()) {
            return;
        }

        if (wordMap.containsKey(word)) {
            wordMap.put(word, wordMap.get(word) + 1);
        } else {
            wordMap.put(word, 1);
        }
    }

    /**
     * Adds each word in the given sentence to the occurrence count map.
     */
    public void addSentence(String sentence) {
        if (sentence == null || sentence.isEmpty()) {
            return;
        }

        String[] words = sentence.split(" ");

        for (String word : words) {
            addWord(word);
        }
    }

    /**
     * Returns an unmodifiable view of the word frequency map.
     */
    public Map<String, Integer> getWordMap() {
        return Collections.unmodifiableMap(wordMap);
    }

    /**
     * Outputs the results of the word count to System.out.
     */
    public void outputResults() {
        for (String word : wordMap.keySet()) {
            System.out.println(word + " : " + wordMap.get(word));
        }
    }
}
