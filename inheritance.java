// Base class (grandparent)
class Vehicle {
    int speed = 50;

    Vehicle() {
        System.out.println("Vehicle constructor called");
    }

    void start() {
        System.out.println("Vehicle is starting...");
    }

    void stop() {
        System.out.println("Vehicle is stopping...");
    }
}

// Intermediate class (parent)
class Car extends Vehicle {
    int speed = 100; // This hides Vehicle's speed

    Car() {
        // Call parent constructor explicitly (optional here, Java does it by default)
        super(); 
        System.out.println("Car constructor called");
    }

    // Method overriding: redefine start() method
    @Override
    void start() {
        System.out.println("Car is starting with key...");
    }

    void displaySpeeds() {
        System.out.println("Car speed: " + speed);          // Car's speed
        System.out.println("Vehicle speed: " + super.speed); // Access parent's speed using super
    }
}

// Final child class (child of Car)
class TeslaCar extends Car {
    String model = "Model S";

    TeslaCar() {
        // Automatically calls Car() constructor, which calls Vehicle()
        System.out.println("TeslaCar constructor called");
    }

    // Overriding start() again
    @Override
    void start() {
        System.out.println("Tesla is starting silently with button...");
    }

    void autoPilot() {
        System.out.println("Tesla is in AutoPilot mode...");
    }
}

// Main class to test everything
public class inheritance{
    public static void main(String[] args) {
        System.out.println("Creating TeslaCar Object:\n");

        // TeslaCar object created
        TeslaCar myTesla = new TeslaCar();

        // Call overridden start() → TeslaCar's version will run
        myTesla.start();      

        // Call inherited method
        myTesla.stop();       

        // TeslaCar-specific method
        myTesla.autoPilot();  

        // Display speeds from Car and Vehicle
        myTesla.displaySpeeds();
    }
}
/*
 Inheritance lets you:
 
    Reuse code
    Override behavior
    Extend and specialize functionality
    Access parent features using super
    Organize classes in hierarchy
    
 */