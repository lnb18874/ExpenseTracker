# Expense Tracker

A command-line expense tracking application built with Java. Data is persisted in JSON format using Jackson.

Project idea from [roadmap.sh](https://roadmap.sh/projects/expense-tracker).

## Features

- **Add** expenses with description, amount, month, and category
- **List** expenses (all, by month, or by category)
- **Update** expense amount by ID
- **Delete** expense by ID
- **Summary** (total, by month, or by category)
- **Budget** tracking with overspend alert
- JSON file persistence

## Usage

```bash
add <description> <amount> <month(1-12)> <category>   Add a new expense
update <id> <amount>                                   Update expense amount by ID
delete <id>                                            Delete expense by ID
list [month|category]                                  List expenses (all, by month, or by category)
summary [month|category]                               Show total summary (by month or by category)
budget <amount>                                        Set monthly budget
help                                                   Show help
```

### Examples

```bash
java org.example.Main add lunch 50 3 food
java org.example.Main add coffee 5 3 food
java org.example.Main list
java org.example.Main list 3
java org.example.Main list food
java org.example.Main summary
java org.example.Main summary 3
java org.example.Main budget 1000
```

## Build

```bash
mvn package
java -cp target/ExpenseTracker-1.0-SNAPSHOT.jar org.example.Main <command> [args]
```

## Tech Stack

- Java 24
- Maven
- Jackson 2.17.2
