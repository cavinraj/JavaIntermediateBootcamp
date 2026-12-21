package JavaStreamsAPI;

import java.util.List;

public class StreamOne {
    
    void main() {
        List<Integer> numbers = List.of(3, 8, 12, 5, 20, 7, 14);

        List<Integer> newNumbers = numbers.stream()
                // filters numbers in list [ .filter() uses boolean lambda parameter to filter elements in list, ONLY RETURNS elements that is TRUE]
               .filter(n -> n%2 == 0)

               // maps numbers in list to new values [.map() uses lambda as parameter to transform each element in list to new values]
               .map(n -> n*10)

               // creates new list from the updated elements
               .toList();

        IO.println(newNumbers);


        long finalCount = numbers.stream()
                .filter(n -> n>10)
                .count();

        IO.println(finalCount);
    }
}
