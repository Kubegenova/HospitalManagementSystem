# HospitalManagementSystem

Java console app for OOP Assignment 2. It lets you view patients, doctors, departments, and appointments, find people by ID, update doctor specialization, and manage patient bills.

UML diagram: `docs/uml-diagram.png`

## How to run
Open the project in IntelliJ IDEA and run `src/Main.java`. Then choose options `0`–`8` in the console.

## Tests

| Scenario | Input | Expected | Actual |
| :--- | :--- | :--- | :--- |
| Create patients and doctors | 3 patients, 3 doctors | Unique IDs | OK (IDs 1–6) |
| Invalid name, age or salary | Blank name, age -5, negative salary | Default or unchanged | OK |
| Charge 2000 to balance 5000 | Menu 6, ID 1, 2000 | 7000 | OK (7000.0) |
| Pay 3000 from balance 7000 | Menu 7, ID 1, 3000 | 4000 | OK (4000.0) |
| Pay 5000 from balance 4000 | Menu 7, ID 1, 5000 | Rejected, still 4000 | OK (4000.0) |
| Zero or negative amount | Menu 6/7, 0 or -100 | Rejected | OK |
| Update doctor specialization | Menu 8, ID 5, Pediatrics, then Menu 4 | Updated in appointment | OK |
| Display department / appointment | Menu 3 and 4 | Shows all linked data | OK |
| Unknown ID or wrong input | Menu 5, ID 99 / letters in menu | Error, menu keeps running | OK |
| Exit | Menu 0 | Program closes | OK |

