# Parking Lot (OOP Assignment 1, variant 0)

A small Java program that manages parking spots.

- `ParkingSpot` - one spot: code, floor, price per hour, occupied state.
- `ParkingLot` - keeps spots in an array: add, remove by ID, search, average price, available spots.
- `Main` - demonstrates all features.
- `ParkingTest` - PASS/FAIL checks (normal, boundary, invalid).

## How to run

```
javac -d out src/*.java
java -cp out Main
java -cp out ParkingTest
```
