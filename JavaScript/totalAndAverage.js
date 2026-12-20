const prompt = require("prompt-sync")();
let sum = 0;
let average = 0;

	for(let counter = 1; counter <= 5; counter++){
	  	number = Number(prompt("Enter a number: "));
		  sum+= number;
		}
			 console.log("The Total is " + sum);
			 
		average = sum / 2;
		
		  console.log("The Average is " + average);
	
