import java.util.Scanner;
public class totalAndAverage{
public static void main (String[] args){
	Scanner input = new Scanner(System.in);
	
int sum = 0;
int average = 0;

	for(int counter = 1; counter <= 5; counter++){
	  	System.out.print("Enter a number: ");
	  int number= input.nextInt();
	  sum+= number;
		}
			 System.out.println("The Total is " + sum);
			 
		average = sum / 2;
		
		  System.out.println("The Average is " + average);
	}
}
