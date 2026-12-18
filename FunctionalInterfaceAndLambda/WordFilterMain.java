package FunctionalInterfaceAndLambda;

import java.util.ArrayList;
import java.util.List;

@FunctionalInterface
interface WordFilter {
    // blueprint and shape of lambda
    boolean test(String word);
}

@FunctionalInterface
interface WordTransformer {
    // blueprint and shape of lambda
    String transform(String word);
}

public class WordFilterMain {
    void main() {
        List<String> words = List.of("java", "lambda", "code", "programming", "ai", "developer", "bug", "data");

        IO.println(filter(words, (word) -> word.length() > 4,(word) -> word.toUpperCase()));
        IO.println(filter(words, (word) -> word.contains("a"),(word) -> word.toUpperCase()));
        IO.println(filter(words, (word) -> word.length() % 2 == 0 && word.charAt(0) != 'c',(word) -> word.toUpperCase()));
    }

    // pass the functional interface as parameter into this method so that we can pass in lambdas later
    //pass the blueprint to Filter Words and also Transform Words (how it works, user will decide)
    List<String> filter(List<String> words, WordFilter wordFilter, WordTransformer wordTransformer) {
        List<String> results = new ArrayList<>();
            for (int i = 0;i < words.size();i++) {
                String word = words.get(i);
                if (wordFilter.test(word)) {
                    String transformedWord = wordTransformer.transform(word);
                    results.add(transformedWord);
                }
            }
        return results;
    }

}
