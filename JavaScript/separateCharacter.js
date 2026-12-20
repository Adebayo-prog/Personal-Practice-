const prompt = require("prompt-sync")();
let word = prompt("Enter a word: ");

for (let index = 0; index < word.length; index++) {
    console.log(word[index]);
}
