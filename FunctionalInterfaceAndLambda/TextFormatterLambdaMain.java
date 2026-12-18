package FunctionalInterfaceAndLambda;

@FunctionalInterface
interface TextFormatter {
    String format(String text);
}

public class TextFormatterLambdaMain {

    void main() {
        IO.println(applyFormat("java", (string) -> string.toUpperCase()));
        IO.println(applyFormat("java", (string) -> "[" + string + "]"));
    }

    String applyFormat(String text, TextFormatter formatter) {
        return formatter.format(text);
    }
}
