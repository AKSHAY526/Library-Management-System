# Library Management System

A console-based Library Management System built in Java that supports book management, patron management, lending, and reservations.

---

## Features

- Add, update, remove, and search books (by title, author, ISBN)
- Register and manage library patrons
- Checkout and return books with automatic fine calculation
- Reserve books that are currently checked out (FIFO queue)
- Auto-assign reserved books to next patron on return
- Notification system when reserved book becomes available
- Full borrowing history per patron
- Logging of all key events using `java.util.logging`

---

## Project Structure

```
src/
├── Main.java
├── entities/
│   ├── Book.java
│   ├── Patron.java
│   ├── Transaction.java
│   └── Reservation.java
├── Enum/
│   ├── BookStatus.java
│   ├── PatronStatus.java
│   └── TransactionStatus.java
├── interfaces/
│   ├── IBookService.java
│   ├── IPatronService.java
│   ├── ITransactionService.java
│   └── IReservationService.java
├── services/
│   ├── BookService.java
│   ├── PatronService.java
│   ├── TransactionService.java
│   ├── ReservationService.java
│   └── LibraryManager.java
├── observer/
│   ├── BookAvailableObserver.java
│   └── NotificationService.java
├── factory/
│   └── TransactionFactory.java
└── strategy/
    ├── FineCalculationStrategy.java
    └── PerDayFineStrategy.java
```

---

## OOP Concepts Applied

- **Encapsulation** — All entity fields are private with getters/setters
- **Abstraction** — Service interfaces (`IBookService`, `IPatronService`, etc.) define contracts
- **Polymorphism** — `FineCalculationStrategy` allows swappable fine logic at runtime
- **Inheritance** — Enums extend base enum behavior; `NotificationService` implements `BookAvailableObserver`

---

## SOLID Principles

| Principle | How Applied |
|---|---|
| Single Responsibility | Each service handles one domain (Book, Patron, Transaction, Reservation) |
| Open/Closed | Fine strategy is open for extension without modifying `TransactionService` |
| Liskov Substitution | Any `FineCalculationStrategy` impl can replace another |
| Interface Segregation | Separate interfaces per service, not one god interface |
| Dependency Inversion | `LibraryManager` depends on interfaces, not concrete classes |

---

## Design Patterns

### 1. Observer Pattern
- `BookAvailableObserver` interface + `NotificationService` implementation
- `LibraryManager` notifies all registered observers when a reserved book becomes available on return

### 2. Factory Pattern
- `TransactionFactory.createCheckoutTransaction()` centralizes transaction creation
- Ensures consistent initialization of all transaction fields

### 3. Strategy Pattern
- `FineCalculationStrategy` interface with `PerDayFineStrategy` (2 units/day)
- Fine logic is injected into `TransactionService` — easily swappable without changing core logic

---

## How to Run

**Compile:**
```bash
javac -d out $(find src -name "*.java")
```

**Run:**
```bash
java -cp out Main
```

**On Windows:**
```powershell
Get-ChildItem -Recurse -Filter "*.java" src | ForEach-Object { $_.FullName } | ForEach-Object { javac -d out $_ }
java -cp out Main
```

---

## Fine Calculation

- Books are due 14 days after checkout
- Overdue fine: **2 units per day** late
- Fine is calculated automatically on return

---

## Class Diagram

```
+------------------+         +-------------------+
|   <<interface>>  |         |   <<interface>>   |
|   IBookService   |         |  IPatronService   |
+------------------+         +-------------------+
        ▲                            ▲
        |                            |
+------------------+         +-------------------+
|   BookService    |         |   PatronService   |
+------------------+         +-------------------+
        |                            |
        |      +------------------+  |
        +----->|  LibraryManager  |<-+
               +------------------+
               |  IBookService    |
               |  IPatronService  |       +-------------------------+
               |  ITransactionSvc |       | <<interface>>           |
               |  IReservationSvc |       | BookAvailableObserver   |
               |  observers[]     |------>+-------------------------+
               +------------------+               ▲
                      |                           |
          +-----------+-----------+    +---------------------+
          |           |           |    |  NotificationService|
          ▼           ▼           ▼    +---------------------+
  +-------------+ +----------+ +------------------+
  |TransactionSvc| |Reservation| |  FineCalculation |
  |             | |  Service  | |    Strategy      |
  | fineStrategy|  +----------+ | <<interface>>    |
  +------+------+               +--------+---------+
         |                               |
         ▼                               ▼
  +------------------+        +---------------------+
  |TransactionFactory|        | PerDayFineStrategy  |
  +------------------+        +---------------------+

Entities:
+----------+       +----------+       +-------------+       +-------------+
|   Book   |       |  Patron  |       | Transaction |       | Reservation |
+----------+       +----------+       +-------------+       +-------------+
| title    |       | patronId |       | txId        |       | reservId    |
| author   |       | name     |       | patronId    |       | patronId    |
| isbn     |       | contact  |       | bookIsbn    |       | bookIsbn    |
| year     |       | status   |       | borrowDate  |       | date        |
| status   |       | history[]|       | dueDate     |       +-------------+
+----------+       +----------+       | returnDate  |
                                      | fineAmount  |
                                      | status      |
                                      +-------------+

Enums:
BookStatus: AVAILABLE | BORROWED | RESERVED | LOST
PatronStatus: ACTIVE | INACTIVE | BANNED
TransactionStatus: ACTIVE | RETURNED | OVERDUE
```
