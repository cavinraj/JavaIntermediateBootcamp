package MethodReference;

public class WordMeasurerMain {

    @FunctionalInterface
    interface WordMeasurer {
        int measure(String word);
    }

    void main() {
        IO.println(getLength("programming", String::length));
    }

    int getLength(String word, WordMeasurer measurer) {
        return  measurer.measure(word);
    }
}
