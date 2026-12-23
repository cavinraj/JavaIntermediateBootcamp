package Generics;

import java.util.List;

public class BoundedAndWildcardGeneric {
    
    void main() {
        List<Integer> numbers = List.of(15, 42, 8, 27);
        List<Double> doubles = List.of(3.5, 9.8, 1.2);

        IO.println(findMax(numbers));
        IO.println(findMax(doubles));

        List<String> helpMessage = List.of("save","me","jesus");

        printSizeAndItems(numbers);
        printSizeAndItems(helpMessage);

    }

    // Bounded Generic Method
    <T extends Number> double findMax(List<T> numbers) {
        double largest = numbers.getFirst().doubleValue();
        for (T number : numbers) {
            double doubleNumber = number.doubleValue();
            if (doubleNumber > largest) {
                largest = doubleNumber;
            }
        }
        return largest;
    }

    // Wildcard Generic Method
    void printSizeAndItems(List<?> items) {
        IO.println();

        IO.println("Size : " + items.size());

        for (Object object : items) {
            IO.println(object);
        }

    }
}
