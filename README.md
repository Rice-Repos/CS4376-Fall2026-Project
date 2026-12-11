# Library System

A small, console-based Java implementation of three library use cases: **rent an item**, **return an item**, and **reserve an item**. It was built from a domain model, a design class diagram (DCD), and interaction diagrams, and only includes the classes needed for these use cases.

## Use cases and rules

| Use case | Succeeds when | Effect |
|---|---|---|
| `rentItem` | The item is available and is not reserved by someone else | Item becomes unavailable and a `Checkout` is recorded. If the renter holds the reservation, it is cleared. |
| `returnItem` | The user has an open checkout for the item | The checkout gets a return date and the item becomes available again |
| `reserveItem` | The item is currently checked out and has no existing reservation | A `Reserve` is recorded (one reservation per item at a time) |

Each method returns `true` on success and `false` on failure.

## Classes

| Class | Role |
|---|---|
| `UserController` | Handles the use cases (`rentItem`, `returnItem`, `reserveItem`) and keeps the checkout and reservation lists |
| `Item` | A library item with an ID, title and availability |
| `User` | A user with an ID and name |
| `Checkout` | Records a rental: item, user, checkout date and return date |
| `Reserve` | Records a reservation: item, user and reservation date |
| `Main` | Console menu for trying out the use cases |

## Requirements

- Java 8 or later (developed and tested with a recent JDK)

## Build and run

From the repository root:

```bash
cd LibraryCheckout
javac -d out src/*.java
java -cp out Main
```

## Using the program

The system starts with sample data:

- Users: Bob (ID 1), Alice (ID 2), Jake (ID 3)
- Books: "Dune: Messiah" (ID 1), "1984" (ID 2), "The Road" (ID 3)

Choose a command from the menu:

```
press 1 to add user
press 2 to add book
press 3 to rent book
press 4 to return book
press 5 to reserve book
type EXIT to leave
```

Commands 3–5 ask for a user ID and an item ID, then print `true` or `false` for the result.

### Example session

1. Bob rents "Dune: Messiah" (`3`, user `1`, item `1`) -> `true`
2. Alice tries to rent it (`3`, user `2`, item `1`) -> `false` (unavailable)
3. Alice reserves it (`5`, user `2`, item `1`) -> `true`
4. Jake tries to reserve it (`5`, user `3`, item `1`) -> `false` (already reserved)
5. Bob returns it (`4`, user `1`, item `1`) -> `true`
6. Jake tries to rent it (`3`, user `3`, item `1`) -> `false` (reserved by Alice)
7. Alice rents it (`3`, user `2`, item `1`) -> `true` (her reservation is cleared)

## Design notes

- The DCD names the rental operation `checkoutItem`; the code calls it `rentItem` to match the use case name.
- Classes and attributes not needed for these three use cases (such as `Catalog`, `Alert`, `Librarian`, `Patron` and the `Item` subclasses) are intentionally left out.
- Dates are stored as `java.time.LocalDate`.
