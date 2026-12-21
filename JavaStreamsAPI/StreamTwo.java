package JavaStreamsAPI;

import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class StreamTwo {
    
    record Product(String name, String category, double price) {}

    List<Product> cart = List.of(
        new Product("Laptop", "Tech", 1200.0),
        new Product("Mouse", "Tech", 25.0),
        new Product("Coffee", "Food", 5.0),
        new Product("Headphones", "Tech", 150.0),
        new Product("Sandwich", "Food", 12.0),
        new Product("Desk", "Furniture", 300.0)
    );

    void main() {
        
        boolean isCoffee = cart.stream()
                               .anyMatch(p -> p.name().equals("Coffee"));
        
        IO.println(isCoffee);

        Product product = cart.stream()
                              .filter(p -> p.price() < 10)
                              .findFirst()
                              .orElse(new Product("None", "None", 0));

        IO.println(product.name());

        Map<String,List<Product>> itemByCategory = cart.stream()
                                                      .collect(Collectors.groupingBy(Product::category));

        IO.println(itemByCategory.get("Food"));


    }
}
