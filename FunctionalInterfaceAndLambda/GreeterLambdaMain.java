package FunctionalInterfaceAndLambda;

//TIPS :

// The interface is the remote control that tells the shape of the lambda and the inputs
@FunctionalInterface
interface Greeter {
    void greet(String name);
}

public class GreeterLambdaMain {
    void main() {
        // Call the helper function
        welcomeGuest("DOOM", (name) -> IO.println("Welcome " + name + " to Latveria !!!"));
    }

    // Reference the Greeter interface to pass custom lambda functions inside it
    void welcomeGuest(String guestName, Greeter greeter) {
        // Runs the lambda using the abstract function in the Interface
        greeter.greet(guestName);
    }
}
