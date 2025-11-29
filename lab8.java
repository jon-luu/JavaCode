//Jonathan Luu

import java.util.Scanner;

public class lab8 {
    public static void main(String[] args) {
        Scanner key = new Scanner(System.in);

        System.out.println("Welcome to the Apple tester!!!");
        System.out.println("Creating the first apple!");
        Apple apple1 = new Apple();

        System.out.println("Default values of the first apple object:");
        apple1.writeOutput();

        System.out.println("Enter the type of the second apple object:");
        String type = key.nextLine();

        System.out.println("Enter the weight of the second apple object:");
        double weight = key.nextDouble();

        System.out.println("Enter the price of the second apple object:");
        double price = key.nextDouble();

        System.out.println("Creating the second apple object!");
        Apple apple2 = new Apple(type, weight, price);

        System.out.println("Values of the second apple object:");
        apple2.writeOutput();

    }
}

// Apple class definition (no main method)
class Apple {
    // Instance variables
    private String type;
    private double weight;
    private double price;

    // Default Constructor
    public Apple() {
        this.type = "Gala";
        this.weight = 0.5;
        this.price = 0.88;
    }

    // Parameterized Constructor
    public Apple(String xType, double xWeight, double xPrice) {
        setType(xType);
        setWeight(xWeight);
        setPrice(xPrice);
    }

    // Mutators (Setters) with validation
    public void setType(String xType) {
        if (xType.equals("Red Delicious") || xType.equals("Golden Delicious") ||
            xType.equals("Gala") || xType.equals("Granny Smith")) {
            this.type = xType;
        } else {
            System.out.println("Invalid value for type!");
            this.type = null;
        }
    }

    public void setWeight(double xWeight) {
        if (xWeight >= 0 && xWeight <= 2) {
            this.weight = xWeight;
        } else {
            System.out.println("Invalid value for weight!");
            this.weight = 0.0;
        }
    }

    public void setPrice(double xPrice) {
        if (xPrice >= 0) {
            this.price = xPrice;
        } else {
            System.out.println("Invalid value for price!");
            this.price = 0.0;
        }
    }

    // Accessors 
    public String getType() {
        return this.type;
    }

    public double getWeight() {
        return this.weight;
    }

    public double getPrice() {
        return this.price;
    }

    // Method to display apple info
    public void writeOutput() {
        System.out.println("Type: " + this.type);
        System.out.println("Weight: " + this.weight + " kg");
        System.out.println("Price: $" + this.price);
    }
}
