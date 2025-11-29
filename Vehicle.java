//Jonathan Luu

public class Vehicle {

    private String manufacturersName;
    private int numberOfCylinders;
    private String ownersName;

    //Default constructor
    public Vehicle() {
        this.manufacturersName = "none";
        this.numberOfCylinders = 1;
        this.ownersName = "none";
    }

    //Parameterized constructor
    public Vehicle(String manuName, int numCylinders, String owner) {
        setManufacturersName(manuName);
        setNumberOfCylinders(numCylinders);
        setOwnersName(owner);
    }

    //Accessors
    public String getManufacturersName() {
        return manufacturersName;
    }

    public int getNumberOfCylinders() {
        return numberOfCylinders;
    }

    public String getOwnersName() {
        return ownersName;
    }

    //Mutators
    public void setManufacturersName(String manufacturersName) {
        if (manufacturersName != null)
            this.manufacturersName = manufacturersName;
    }

    public void setNumberOfCylinders(int numberOfCylinders) {
        if (numberOfCylinders > 0)
            this.numberOfCylinders = numberOfCylinders;
    }

    public void setOwnersName(String ownersName) {
        if (ownersName != null)
            this.ownersName = ownersName;
    }

    //Equals method
    public boolean equals(Vehicle other) {
        if (other == null) return false;
        return this.manufacturersName.equals(other.manufacturersName) &&
               this.numberOfCylinders == other.numberOfCylinders &&
               this.ownersName.equals(other.ownersName);
    }

    //toString
    public String toString() {
        return "Manufacturer's Name: " + manufacturersName +
               "\nNumber Of Cylinders: " + numberOfCylinders +
               "\nOwner's Name: " + ownersName;
    }
}
