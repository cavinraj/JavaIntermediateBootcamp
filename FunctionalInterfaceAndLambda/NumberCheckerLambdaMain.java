package FunctionalInterfaceAndLambda;

@FunctionalInterface
interface NumberChecker {
    boolean check(int number);
}

public class NumberCheckerLambdaMain {

    void main() {
        IO.println(testNumber(8, (number) -> number % 2 == 0));
        IO.println(testNumber(5, (number) -> number > 10));
    }

    boolean testNumber(int number, NumberChecker checker) {
        return checker.check(number);
    }
}
