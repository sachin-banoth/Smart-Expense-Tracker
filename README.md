# Smart Expense Tracker

A Java full-stack application for tracking expenses and monthly budgets.

## Features
- Responsive dashboard
- Add, edit and delete expenses
- Monthly budget, balance and category totals
- Budget warnings
- Persistent MySQL storage

## Requirements
JDK 17+, Maven 3.6.3+, MySQL Server.

## Setup (Windows PowerShell)
1. Start MySQL and execute database/schema.sql in MySQL Workbench.
2. Open the repository in VS Code.
3. Configure database credentials in the terminal (do not commit passwords):

```powershell
$env:DB_USER="root"
$env:DB_PASSWORD="your-local-password"
mvn spring-boot:run
```

4. Open http://localhost:8080 in your browser. Hibernate creates the tables automatically. Optional DB_URL environment variable overrides the default JDBC URL.

## API
- GET /api/expenses?month=2026-12
- POST /api/expenses
- PUT /api/expenses/{id}
- DELETE /api/expenses/{id}
- GET /api/budget?month=2026-12
- PUT /api/budget

Expense JSON fields: category, amount, date (YYYY-MM-DD).
Budget JSON fields: month (YYYY-MM), amount.

## Original console application
```bash
javac ExpenseTracker.java
java ExpenseTracker
```

The console version stores data only in memory. The web version uses MySQL.

## Limitations
Local single-user educational application, without authentication. Do not expose it publicly without adding authentication and production security. Database schema updates are managed by Hibernate for development. The application has not been integration-tested against a running MySQL instance.
