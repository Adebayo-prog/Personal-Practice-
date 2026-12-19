const prompt = require("prompt-sync")();

number = Number(prompt("Enter a number: "));

for (let counter = 1; counter <= number; counter++) {
    if(counter % 2 == 0){
    console.log(counter);
}
}
