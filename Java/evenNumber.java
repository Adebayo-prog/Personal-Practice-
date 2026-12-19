import java.util.Scanner;
public class evenNumber{
	public static void main (String[] args){
		Scanner input = new Scanner(System.in);

	  	System.out.print("Enter a number: ");
		int number= input.nextInt();
		
		for(int counter= 1; counter<= number; counter++){
		    if(counter % 2 == 0){
		  		    System.out.println(counter);
		  		  }
		    }
			}
}
