package Generics;

public class GenericsOne {
    
    class Storage<T> {
        private T item;

        void save(T item) {
            this.item = item;
        }

        T retrieve() {
            return item;
        }

    }

    void main() {
        Storage<String> string = new Storage<>();
        string.save("Spring Boot");

        Storage<Double> decimal = new Storage<>();
        decimal.save(99.99);

        IO.println(string.retrieve());
        IO.println(decimal.retrieve());
    }
}
