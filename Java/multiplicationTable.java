import java.util.Scanner;
public class sumOfNumbers{
public static void main (String[] args){
		Scanner input = new Scanner(System.in);

	  	System.out.print("Enter a number: ");
		int number= input.nextInt();
		
		for(int counter = 1; counter <= 12; counter++){
		  		  
		  System.out.println(number + "x" + counter + "=" + (number*counter));
		
		}
				
		}
}
