//Jonathan Luu

public class Car extends Vehicle {

    private double gasMileage;
    private int numberOfPassengers;

    //Default constructor
    public Car() {
        super();
        this.gasMileage = 0.0;
        this.numberOfPassengers = 0;
    }

    //Parameterized constructor
    public Car(String manuName, int numCylinders, String owner, double mileage, int passengers) {
        super(manuName, numCylinders, owner);
        setGasMileage(mileage);
        setNumberOfPassengers(passengers);
    }

    //Accessors
    public double getGasMileage() {
        return gasMileage;
    }

    public int getNumberOfPassengers() {
        return numberOfPassengers;
    }

    //Mutators
    public void setGasMileage(double gasMileage) {
        if (gasMileage >= 0)
            this.gasMileage = gasMileage;
    }

    public void setNumberOfPassengers(int numberOfPassengers) {
        if (numberOfPassengers >= 0)
            this.numberOfPassengers = numberOfPassengers;
    }

    //Equals
    public boolean equals(Car other) {
        if (!super.equals(other)) return false;
        return this.gasMileage == other.gasMileage &&
               this.numberOfPassengers == other.numberOfPassengers;
    }

    //toString
    public String toString() {
        return super.toString() +
               "\nGas Mileage: " + gasMileage + " gallons" +
               "\nNumber of Passengers: " + numberOfPassengers;
    }
}
