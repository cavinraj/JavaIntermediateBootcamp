package Generics;

import java.util.ArrayList;
import java.util.List;

public class GenericsCapstone {
    
    record Product(String name, double price) {}

    @FunctionalInterface
    interface ItemFilter<T> {
        boolean match(T item);
    }

    @FunctionalInterface
    interface FieldExtractor<T, R> {
        R extract(T item);
    }

    class Repository<T> {
        private List<T> repository = new ArrayList<>();

        void add(T item) {
            repository.add(item);
        }

        List<T> getAll() {
            return repository;
        }

        List<T> findBy(ItemFilter<T> filter) {
            List<T> newRepo = new ArrayList<>();

            for (T item : repository) {
                if (filter.match(item)) {
                    newRepo.add(item);
                }
            }

            return newRepo;
        }
    }

    void main() {
        Repository<Product> products = new Repository<>();

        products.add(new Product("Laptop", 1200.0));
        products.add(new Product("Mouse", 25.0));
        products.add(new Product("Keyboard", 75.0));
        products.add(new Product("Monitor", 300.0));

        List<Product> productsOver$50 = products.findBy(p -> p.price() > 50.0);
        IO.println(productsOver$50);

        List<Double> productPrices = extractField(productsOver$50, p -> p.price());
        double productsAverage = calculateAverage(productPrices);
        IO.print(productsAverage);
    }

    <T, R> List<R> extractField(List<T> items, FieldExtractor<T, R> extractor) {

        List<R> convertedList = new ArrayList<>();
        for (T item : items) {
            convertedList.add(extractor.extract(item));
        }
        return convertedList;

    }

    double calculateAverage(List<? extends Number> numbers) {
        double total = 0.0;

        if (!numbers.isEmpty()) {
            for (Number number : numbers) {
                double doubleNum = number.doubleValue();
                total += doubleNum;
            }

            double average = total / numbers.size();
            return average;
        }

        return total;
    }

}
