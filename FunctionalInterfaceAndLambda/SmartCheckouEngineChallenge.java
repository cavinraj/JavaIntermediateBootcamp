package FunctionalInterfaceAndLambda;

import java.util.List;

public class SmartCheckouEngineChallenge {
    
    @FunctionalInterface
    interface CartItemFilter {
        boolean match(Product item);
    }

    @FunctionalInterface
    interface PriceAdjuster {
        double adjust(Product item);
    }

    @FunctionalInterface
    interface AdjustedPriceDisplayer {
        void display(Product item, double adjustedPrice);
    }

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
        IO.println(checkoutTotal(
            cart,
            item -> item.category().equals("Tech"),
            filteredItem -> filteredItem.price() * 0.90,
            (filteredItem,adjustedPrice) -> IO.println(filteredItem.name() + " -> " + adjustedPrice)
        ));

        IO.println();
        
        IO.println(checkoutTotal(
            cart,
            item -> item.price() < 50.0,
            filteredItem -> filteredItem.price(),
            (filteredItem,adjustedPrice) -> IO.println(filteredItem.name() + " => " + adjustedPrice)
        ));

        IO.println();

        IO.println(checkoutTotal(
            cart,
            item -> item.price() >= 100.0,
            filteredItem -> filteredItem.price() - 25.0,
            (filteredItem,adjustedPrice) -> {}
        ));
    }

    double checkoutTotal(List<Product> cart,CartItemFilter cartItemFilter,PriceAdjuster itemPriceFilter, AdjustedPriceDisplayer priceDisplayer) {
        double finalPrice = 0;
        for (Product item : cart) {
            
            if (cartItemFilter.match(item)) {
                double adjustedPrice = itemPriceFilter.adjust(item);
                priceDisplayer.display(item,adjustedPrice);
                finalPrice += adjustedPrice;
            }
        }

        return finalPrice;
    }
}
