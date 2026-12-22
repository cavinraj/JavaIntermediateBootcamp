package Generics;

public class GenericsTwo {
    
    @FunctionalInterface
    interface Transformer<T, R> {

        R transform(T input);
    }

    void main() {
        /*
        Because you are storing the lambda directly in a variable in main() 
        (instead of passing it into a helper method), you write the interface name with its chosen types on the left,
        and the lambda on the right. 
        */
       
        // Fill in T = String, R = Integer, tell Java how the lambda supposed to work
        Transformer<String, Integer> wordLength = s -> s.length();

        /*
        // What Java secretly builds for you behind the scenes:

        Transformer<String, Integer> wordLength = new Transformer<>() {
            @Override
            public Integer transform(String text) {
                return text.length();   // <-- Your lambda code goes right here!
            }
        };
        */

        IO.println(wordLength.transform("Generics"));

        Transformer<Integer, String> score = i -> "Score : " + i;
        IO.println(score.transform(100));
        
    }
}
