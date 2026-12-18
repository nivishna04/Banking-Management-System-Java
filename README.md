# Banking Management System – Java OOP

A console-based educational project for the Codomax Digital Solutions Object-Oriented Programming in Java module.

## Features
- Create Savings and Current accounts
- Deposit and withdraw money
- Check account balance
- View transaction history
- View all accounts
- Validate input and prevent duplicate account numbers

## OOP concepts
- Classes and objects: account and transaction classes
- Constructors: initialize account and transaction objects
- Encapsulation: private account fields
- Inheritance: SavingsAccount and CurrentAccount extend BankAccount
- Abstraction: abstract BankAccount and BankOperations interface
- Polymorphism: different account objects stored as BankAccount references
- Method overriding: subclasses customize withdrawal and account type
- Access modifiers: private, protected and public

## Run (JDK 17 or later)
Open a terminal in this folder and run:

```powershell
javac -d out src\*.java
java -cp out BankingManagementSystem
```

If wildcard compilation does not work, compile the six `.java` files inside `src` together.

## Suggested test
Create a Savings Account with opening balance 5000 and minimum balance 1000. Deposit 1500, withdraw 2000, check the balance (4500), then view transaction history. Try a withdrawal that would take the balance below the minimum.

## Note
This is an educational demo. Account data is held in memory and is cleared when the program exits. It is not connected to a real bank.
