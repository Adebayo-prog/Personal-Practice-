public class divisibleByThree{
public static void main (String[] args){
	
	  int count = 0;
	  
	  	for(int number = 1; number <= 100; number++){
	
      if(number % 3 == 0){
          count++;
      }
    }
    
    System.out.println("The total numbers divisible by 3 is " + count);
	 	  		
			
		}
}
