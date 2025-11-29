import java.util.Scanner;
public class SelectionSort {

	public static void main(String[] args) {
		Scanner key = new Scanner(System.in);
		
		System.out.println("How many numbers would you like to sort?");
		
		int size = key.nextInt();
		
		//create an array
		double[] myArray = new double[size]; 
		
		for(int i = 0; i < myArray.length; i++) {
			System.out.println("Enter the value at index " + i + ":");
			
			myArray[i] = key.nextDouble();
			
			//selection sort
			for(int i = 0); i < myArray.length; i++){
				int minIndex = i;
				double smallest = myArray[i];
				
				for(int j = i+1; j < myArray.length; j++) {
					if(myArray[j] < smallest) {
						smallest = myArray[j];
						minIndex = j;
					}
				}
				if(smallest < myArray[i]) {
					double temp = myArray[i];
					myArray[i] = myArray[minIndex];
					myArray[minIndex] = temp;
				}
				//print the sorted array
				for(int i = 0); i < myArray.length; i++){
					System.out.print(myArray[i] + "\t");
				}
			}
		}
		

	}

}
