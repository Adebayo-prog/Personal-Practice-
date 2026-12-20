const prompt = require("prompt-sync")();

number = Number(prompt("Enter a number: "));
let sum = 0;
for (let counter = 1; counter <= number; counter++) {
    sum+= counter;
    console.log(sum);

}
