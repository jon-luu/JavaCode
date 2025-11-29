//Jonathan Luu

public class Truck extends Vehicle {

    private double loadCapacity;
    private double towingCapacity;

    //Default constructor
    public Truck() {
        super();
        this.loadCapacity = 0.0;
        this.towingCapacity = 0.0;
    }

    //Parameterized constructor
    public Truck(String manuName, int numCylinders, String owner, double load, double tow) {
        super(manuName, numCylinders, owner);
        setLoadCapacity(load);
        setTowingCapacity(tow);
    }

    //Accessors
    public double getLoadCapacity() {
        return loadCapacity;
    }

    public double getTowingCapacity() {
        return towingCapacity;
    }

    //Mutators
    public void setLoadCapacity(double loadCapacity) {
        if (loadCapacity >= 0)
            this.loadCapacity = loadCapacity;
    }

    public void setTowingCapacity(double towingCapacity) {
        if (towingCapacity >= 0)
            this.towingCapacity = towingCapacity;
    }

    //Equals
    public boolean equals(Truck other) {
        if (!super.equals(other)) return false;
        return this.loadCapacity == other.loadCapacity &&
               this.towingCapacity == other.towingCapacity;
    }

    //toString
    public String toString() {
        return super.toString() +
               "\nLoad Capacity: " + loadCapacity +
               "\nTowing Capacity: " + towingCapacity;
    }
}
