package MethodReference;

public class MesssagePrinterAndFormatterMain {

    // custom class with one instance method to test our method reference practice
    class Formatter {
        void printFancy(String message) {
            IO.println("*** " + message + " ***");
        }
    }

    // blueprint of our lambda/method reference
    @FunctionalInterface
    interface MessagePrinter {
        void print(String message);
    }

    void main() {
        // create the object
        Formatter formatter = new Formatter();

        // pass the method reference on the instance object
        display("Java is fun", formatter::printFancy);
    }

    // helper method
    void display(String message, MessagePrinter printer) {
        printer.print(message);
    }

}
