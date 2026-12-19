const prompt = require("prompt-sync")();

number = Number(prompt("Enter a number: "));

for (let counter = 1; counter <= number; counter++) {
    console.log(counter);
}
