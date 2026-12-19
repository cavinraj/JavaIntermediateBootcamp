package MethodReference;
/*
    A Java method reference is a clean shorthand (::) for a lambda expression that does nothing except call an existing method.
    Think of it like handing someone a business card instead of giving them step-by-step directions: if a method already exists and matches what you need, you just point to it by name using the double-colon (::) operator instead of writing out x -> doSomething(x).

    How does the shorthand work?

    Whenever you write a lambda whose only job is passing parameters straight into a single method, Java lets you drop the parameters and arrows:

    • Without method reference (Lambda): names.forEach(name -> System.out.println(name));
    • With method reference: names.forEach(System.out::println);

    Java automatically infers the arguments from the context (like a Stream or functional interface) and plugs them into the referenced method.
 */
public class StringToIntMain {

    @FunctionalInterface
    interface StringToInt {
        int convert(String text);
    }

    void main() {
        // basically calls Integer.parseInt() on the "250"
        IO.println(parseText("250", Integer::parseInt));
    }

    // same thing as lambda, so our method reference will be passed into converter.convert() and be returned
    int parseText(String text, StringToInt converter) {
        return converter.convert(text);
    }
}
