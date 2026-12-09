# Smart Expense Tracker

A beginner-friendly Java console application for tracking daily expenses and managing a budget.

## Features
- Set a monthly budget
- Add categorized expenses
- View expense history
- Calculate total expenses and remaining balance
- Receive budget warnings
- Validate numeric input

## Technologies
Java, OOP, ArrayList, Scanner and exception handling.

## Run locally
Install JDK 8 or newer, then run:

```bash
javac ExpenseTracker.java
java ExpenseTracker
```

## Example
Set a budget of Rs. 10000 and add Food (Rs. 1500), Travel (Rs. 800) and Shopping (Rs. 1200). The total is Rs. 3500 and remaining balance is Rs. 6500.

## Limitations
Data is stored in memory and is lost when the application exits. Monthly reset and persistent storage are not implemented. Amounts use double for this educational example.

## Future improvements
File storage, MySQL integration and a graphical interface.
