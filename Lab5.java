//Jonathan Luu
import java.util.Scanner;
public class Lab5 {

	public static void main(String[] args) {
		Scanner key = new Scanner(System.in);
		
		System.out.println("How many dollars would you like to spend on chocolate from the vending machine?");
		int dollars = key.nextInt();
		
		if(dollars < 0) {
			System.out.println("Invalid value for amount! Exiting the program!");
		}else {
		int bars = dollars; //each dollar buys 1 bar
		int coupons = bars; //each bar gives one coupon
		
		while (coupons >= 6) {
			int newBars = coupons / 6; //redeem coupons for new bars
			bars += newBars; //add new bars to total 
			coupons = (coupons % 6) + newBars; //leftover coupons and coupons from new bars
		}
		System.out.println("You can buy "+bars+" chocolate bars and will have "+coupons+" coupons left!");
		}
	}
}
