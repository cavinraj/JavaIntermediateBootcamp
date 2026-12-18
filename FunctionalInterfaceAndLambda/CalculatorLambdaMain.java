package FunctionalInterfaceAndLambda;

@FunctionalInterface
interface Calculator {
    int calculate(int a, int b);
}
public class CalculatorLambdaMain {
    void main() {
        IO.println(calculate(2, 3, (a,b) -> a + b));

        IO.println(calculate(2, 3, (a, b) -> a * b));
        IO.println(calculate(2, 3, (a, b) -> a - b));
    }



    int calculate(int a, int b, Calculator calculator) {
        return calculator.calculate(a, b);
    }

    //CONCLUSION :
    /*
    // What Java secretly creates behind the scenes for "(a, b) -> a + b":
    new Calculator() {
        @Override
        public int calculate(int a, int b) {
            return a + b;  // <-- YOUR lambda body becomes the body of calculate()!
        }
    } 
    */
}
