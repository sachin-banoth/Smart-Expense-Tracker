# Smart Expense Tracker Web App
Requires Java 17+ and Maven. Run from this folder:
```bash
mvn spring-boot:run
```
Open http://localhost:8080. Set a monthly budget, add or delete expenses and select a month to view totals. H2 stores data in ./data on disk. Keep this directory to retain records. This is a local single-user demo, without authentication; do not expose it publicly. The original console app remains at repository root.
