//Jonathan Luu
import java.util.Scanner;

public class lab7 {
    public static void main(String[] args) {
        Scanner key = new Scanner(System.in);
        
        //Create an array to store gas prices for 7 days
        double[] prices = new double[7];
        double sum = 0;
        
        //Ask user for 7 gas prices and calculate sum
        for (int i = 0; i < 7; i++) {
            System.out.print("Enter the gas price(per gallon) on Day " + (i + 1) + ": ");
            prices[i] = key.nextDouble();
            sum += prices[i];
        }
        
        //Calculate the average gas price
        double average = sum / 7;
        
        // Display the average
        System.out.printf("The average price for 1 gallon of gas during the last 7 days = $%.2f%n", average);
        System.out.println("The price was above average on");
        
        //Check which days were above average and display them
        for (int i = 0; i < 7; i++) {
            if (prices[i] > average) {
                System.out.printf("Day %d: $%.2f%n", (i + 1), prices[i]);
            }
        }
    }
}
