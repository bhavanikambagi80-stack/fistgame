let mynumber = Math.floor(Math.random() * 100) + 1;

function checkGuess(){

    let guess =
        document.getElementById("guess").value;

    if(guess == mynumber){
        document.getElementById("result").innerHTML =
            "WOOHOO.. CORRECT";
    }
    else if(guess > mynumber){
        document.getElementById("result").innerHTML =
            "Your number is too large";
    }
    else{
        document.getElementById("result").innerHTML =
            "Your number is too small";
    }
}