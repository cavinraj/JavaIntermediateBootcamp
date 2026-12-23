package Generics;

import java.util.ArrayList;
import java.util.List;
import Generics.GenericsTwo.Transformer;

public class GenericMethod {
    
    /*
    TO MAKE A METHOD WORK ON ANY TYPE (String, Integer, Product, Employee), you add <T> right before the return type:

        Generic method: works on ANY type T!
        <T> List<T> filter(List<T> items, CustomFilter<T> rule) {
            List<T> results = new ArrayList<>();
            for (T item : items) {
                if (rule.test(item)) {
                    results.add(item);
                }
            }
            return results;
        }
    */

    /*
    The Syntax Rule to Remember
        Look at the method signature:

        Java
        <T> List<T> filter(List<T> items, CustomFilter<T> rule)
        ^     ^              ^                        ^
        1     2              3                        4

        1. <T> before the return type: Tells Java, "Hey, T is a generic placeholder for this method." (Without this, Java will give you a red error thinking T is a missing class name!)

        2. List<T>: The return type uses T.

        3. List<T> items: The input list uses T.

        4. CustomFilter<T> rule: The functional interface uses the same T.
    */

    void main() {
        List<String> words = List.of("please","save","me","jesus");
        List<Integer> numbers = List.of(7,5,2,5);

        List<String> transformList1 = List.of("java", "spring", "boot");
        List<Integer> transformList2 = List.of(10, 20, 30);

        printFirst(words);
        printFirst(numbers);

        IO.println(transformAll(transformList1, e -> e.length()));
        IO.println(transformAll(transformList2, e -> "$" + e));
    }

    <T> void printFirst(List<T> items) {
        if (!items.isEmpty()) {
            IO.println(items.getFirst());
            return;
        }
        IO.println("Empty list");
    }

    /*
    <T, R>   List<R>   transformAll(  List<T> items,  Transformer<T, R> transformer  )
      (1)      (2)                         (3)                     (4)

        1. <T, R> — The "Heads-Up" to Java (Type Declaration)
        This part is not a return type. It just tells Java: "Hey, in this method I'm going to use two placeholder names: T (for the starting Type) and R (for the Result type). Don't panic when you see them."

        2. List<R> — The Return Type
        This is what the method hands back when it finishes: a List filled with the Result type.

        3. List<T> items — Parameter 1 (The Starting Data)
        The list you pass in, filled with the starting Type.

        4. Transformer<T, R> transformer — Parameter 2 (The Bridge)
        The lambda that connects T to R—it takes one item of type T and turns it into one item of type R.
    */

    <T, R> List<R> transformAll(List<T> items, Transformer<T, R> transformer) {
        List<R> transformedList = new ArrayList<>();
        for (T t : items) {
            R newItem = transformer.transform(t);
            transformedList.add(newItem);
        }
        return  transformedList;
    }


    /*
    The "Find & Replace" Trick
    Whenever a generic signature looks confusing, mentally do a Find & Replace with real types from your main() method.

    When you ran transformAll(transformList1, e -> e.length()), Java saw List<String> and .length() (which returns an Integer), so it silently replaced every T → String and every R → Integer:

    What you wrote: <T, R> List<R>       transformAll(List<T> items,      Transformer<T, R> transformer)

    Final Generic setting : What Java sees for transformList1: List<Integer> transformAll(List<String> items, Transformer<String, Integer> transformer)
    */
}
