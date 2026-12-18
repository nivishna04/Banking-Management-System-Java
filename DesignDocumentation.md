# Design Documentation – Banking Management System

## Project overview
A console Java application that models basic banking operations and demonstrates object-oriented programming.

## Class responsibilities
- `BankOperations`: interface defining deposit, withdrawal, balance and history operations.
- `BankAccount`: abstract parent class containing shared account data and common operations.
- `SavingsAccount`: applies a minimum-balance rule.
- `CurrentAccount`: represents a current account and stores an overdraft limit setting.
- `Transaction`: records transaction type, amount, resulting balance and timestamp.
- `BankingManagementSystem`: menu-driven application that accepts user input and coordinates account operations.

## OOP implementation
- Encapsulation: account fields are private.
- Inheritance: SavingsAccount and CurrentAccount extend BankAccount.
- Abstraction: BankAccount is abstract and BankOperations is an interface.
- Polymorphism: account objects are managed through BankAccount references.
- Method overriding: subclasses override withdraw() and getAccountType().
- Constructors initialize objects; public, private and protected modifiers control access.

## Workflow
1. User creates a savings or current account.
2. The application validates details and stores the account by account number.
3. User selects deposit, withdrawal, balance or history.
4. Successful money movements update the balance and append a transaction record.

## Validation and limitations
Account numbers must be unique; names must not be blank; opening balance and transaction amounts are validated. Savings accounts preserve the configured minimum balance. This educational demo stores accounts in memory only; it is not production banking software.

## Future improvements
Persistent database/file storage, customer authentication, account transfers, automated tests, and BigDecimal-based money calculations.
