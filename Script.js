let balance = 5000;

function deposit() {
    let amt = Number(document.getElementById("amount").value);
    balance += amt;
    document.getElementById("result").innerText =
        "Deposited: " + amt;
}

function withdraw() {
    let amt = Number(document.getElementById("amount").value);

    if (amt > balance) {
        document.getElementById("result").innerText =
            "Insufficient Balance";
    } else {
        balance -= amt;
        document.getElementById("result").innerText =
            "Withdrawn: " + amt;
    }
}

function checkBalance() {
    document.getElementById("result").innerText =
        "Balance: " + balance;
}
