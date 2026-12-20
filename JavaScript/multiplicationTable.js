const prompt = require("prompt-sync")();

number = Number(prompt("Enter a number: "));

for (let counter = 1; counter <= 12; counter++) {
        console.log(number + "x" + counter + "=" + (number*counter));

}
