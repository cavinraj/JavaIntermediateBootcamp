package com.example.hello_spring;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


// @RestController: Tells Spring Boot, "This class handles incoming web requests and sends data back."
@RestController
public class HelloController {
    
    record Product(String name, String category, double price) {}

    // @GetMapping("/hello"): Maps a URL path (http://localhost:8080/hello) directly to that Java method.
    @GetMapping("/hello")
    public String sayHello() {
        return "Hello from Spring Boot!";
    }

    @GetMapping("/product")
    // Automatic JSON: Notice getProduct() just returns a normal Java record—Spring Boot automatically converts it into JSON for the browser or any frontend app.
    public Product getProduct() {
        return new Product("Laptop", "Tech", 1200.0);
    }
    
}
