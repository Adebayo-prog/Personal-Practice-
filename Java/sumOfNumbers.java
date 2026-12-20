import java.util.Scanner;
public class sumOfNumbers{
public static void main (String[] args){
		Scanner input = new Scanner(System.in);

int sum = 0;

	  	System.out.print("Enter a number: ");
		int number= input.nextInt();
		
		for(int counter = 1; counter <= number; counter++){
		  sum+= counter;
		  
		  System.out.println(sum);
		
		}
				
		}
}
