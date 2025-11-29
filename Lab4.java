//Jonathan Luu
import java.util.Scanner;

public class Lab4 {
	public static void main(String[] args) {
		Scanner key = new Scanner(System.in);
		
		//Input for packages 
		System.out.println("Enter the total number of software packages ordered: ");
		int packages = key.nextInt();
		
		//Calculate bill
		double cost = packages * 99;
		
		//If and else if statements to check for discounts based on packages purchase
		//Use boolean expressions & (and) to have range for packages entered
		if (packages >= 0 & packages < 10) {
			System.out.println("No discount applied.");
		}else if(packages >= 10 & packages < 20) {
			double discount = cost * 0.2;
			double total = cost - discount;
			System.out.println("Total Bill Amount (before discount) = $" + cost);
			System.out.println("Amount of discount = $" + discount);
			System.out.println("Total Bill Amount (after discount) = $" + total);
		}else if(packages >= 20 & packages < 50) {
			double discount = cost * 0.3;
			double total = cost - discount;
			System.out.println("Total Bill Amount (before discount) = $" + cost);
			System.out.println("Amount of discount = $" + discount);
			System.out.println("Total Bill Amount (after discount) = $" + total);
		}else if(packages >= 50 & packages < 100) {
			double discount = cost * 0.4;
			double total = cost - discount;
			System.out.println("Total Bill Amount (before discount) = $" + cost);
			System.out.println("Amount of discount = $" + discount);
			System.out.println("Total Bill Amount (after discount) = $" + total);
		}else if(packages >= 100) {
			double discount = cost * 0.5;
			double total = cost - discount;
			System.out.println("Total Bill Amount (before discount) = $" + cost);
			System.out.println("Amount of discount = $" + discount);
			System.out.println("Total Bill Amount (after discount) = $" + total);
		}else {
			System.out.println("Invalid value for package count! Exiting the program!");
			System.exit(0);
		}
	}
}