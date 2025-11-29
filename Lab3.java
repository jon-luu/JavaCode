//Jonathan Luu

import java.util.Scanner;

public class Lab3 {

	public static void main(String[] args) {
		Scanner key = new Scanner(System.in);
		
		System.out.println("Welcome to the Stock Transaction Program!");
		
		//Shares bought
		System.out.println("Enter the initial price paid for 1 share of Pelican Corp.: ");
		double initial = key.nextDouble();
		//Checks to see if price entered is positive
		if (initial <= 0) {
			System.out.println("Invalid value entered for prices of shares purchased! Must be greater than 0.\nExiting the program!");
			System.exit(0);
		} 
		
		System.out.println("Enter the number of Pelican Corp. shares purchased: ");
		int shares = key.nextInt();
		//Checks to see if price entered is positive
				if (initial <= 0) {
					System.out.println("Invalid value entered for prices of shares purchased! Must be greater than 0.\nExiting the program!");
					System.exit(0);
				} 
		
		//check to see if shares are greater than 1000 or less than 0
		if (shares <= 0) {
			System.out.println("Invalid value entered for numbers of shares purchased! Exiting the program!");
			System.exit(0);
		} else if (shares > 1000) {
			System.out.println("Invalid value entered. The maximum of shares that can be sold: 1000\nExiting the Program!");
			System.exit(0);
		}
		
		//creates total cost and commission variable
		double total = (initial * shares);
		double commission = (total * 0.02);
		
		System.out.println("Total cost for all shares purchased: $" + total);
		System.out.println("Amount of commision paid to the stockbroker during purchase: $" + commission);
		
		//Shares sold
		System.out.println("Enter the sale price of 1 Pelican Corp.: ");
		double saleprice = key.nextDouble();
		
		System.out.println("Enter the number of Pelican Corp. shares you want to sell: ");
		int sellShares = key.nextInt();
		
		//check to see if shares are greater or less than 0 
		if (shares <= 0) {
			System.out.println("Invalid value entered for numbers of shares purchased! Exiting the program!");
			System.exit(0);
		} else if (shares > 1000) {
			System.out.println("Invalid value entered. The maximum of shares that can be sold: 1000\nExiting the Program!");
			System.exit(0);
		}
		
		double totalsale = (saleprice * sellShares);
		double sellcommission = (totalsale * 0.02);
		
		System.out.println("Total Sales Amount: $" + totalsale);
		System.out.println("Amount of Commision paid to the stockbroker during sale: $" + sellcommission);
		
		//If statement for equal amount of shares purchased and sold to determine profit
		if (shares == sellShares) {
			double profit = totalsale - (total + commission + sellcommission);
			if (profit < 0) {
				System.out.println("The user made a loss of $" + profit + " on the stock sale");
				} else if (profit > 0) {
						System.out.println("The user made a profit of $" + profit + " on the stock sale");
					}
			//Else-if statement for if shares purchased is greater than number of shares sold
		} else if (shares > sellShares){
			double profit = totalsale - (saleprice * sellShares) + commission + sellcommission;
			if (profit < 0) {
				System.out.println("The user made a loss of $" + profit + " on the stock sale");
				} else if (profit > 0) {
						System.out.println("The user made a profit of $" + profit + " on the stock sale");
					}
			//Exits program if the amount of shares sold is greater than amount of sales purchased
		}else {
			System.out.println("Must sell same amount or less shares than purchased.\nExiting the program!");
		}
		
		
		
	}

}
