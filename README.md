# Parking Lot System — Low Level Design (LLD)

A production-grade **Low-Level Design (LLD)** implementation of a Parking Lot System built in **Java**.
This project demonstrates real-world object-oriented design using **SOLID principles**, **Design Patterns**, and **Thread Safety**.

---

## Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Design Patterns](#design-patterns)
- [SOLID Principles](#solid-principles)
- [Project Structure](#project-structure)
- [Class Responsibilities](#class-responsibilities)
- [Vehicle and Spot Mapping](#vehicle-and-spot-mapping)
- [Fee Strategies](#fee-strategies)
- [How to Run](#how-to-run)
- [Sample Output](#sample-output)
- [Edge Cases Handled](#edge-cases-handled)

---

## Overview

This project simulates a real-world parking lot system where:

- Vehicles enter and are assigned a spot automatically
- A ticket is generated on entry with a timestamp
- On exit, the spot is released and a fee is calculated
- Multiple floors and multiple entry/exit points are supported
- Concurrent access is handled safely using synchronization

---

## Features

- Multiple floors with configurable number of parking spots
- Supports multiple vehicle types — Car, Bike, Truck
- Each spot accepts only one specific vehicle size
- Auto-assigns the first available matching spot on entry
- Releases the spot and calculates fee on exit
- Real-time availability tracking per floor
- Thread-safe concurrent entry and exit using `synchronized`
- Pluggable fee strategies — swap fee logic without changing core code
- Custom exceptions for full lot and invalid tickets
- Factory pattern for clean vehicle creation

---

## Design Patterns

**Singleton** — `ParkingLot.java`
> Only one parking lot instance should exist globally

**Strategy** — `FeeStrategy.java`
> Fee calculation logic is swappable at runtime without modifying core code

**Factory** — `VehicleFactory.java`
> Centralizes vehicle creation — no `new Car()` scattered everywhere

---

## SOLID Principles

**S — Single Responsibility**
> Each class has one job. `ParkingSpot` manages itself, `ParkingFloor` manages its spots, `ParkingLot` orchestrates entry and exit

**O — Open/Closed**
> Add a new fee strategy by creating a new class — never modify `ParkingLot`

**L — Liskov Substitution**
> `Car`, `Bike`, `Truck` all extend `Vehicle` — any subclass works wherever `Vehicle` is expected

**I — Interface Segregation**
> `FeeStrategy` has only one method — no bloated interfaces

**D — Dependency Inversion**
> `ParkingLot` depends on the `FeeStrategy` interface, not any concrete implementation

---

## Project Structure
```
parkinglot/
│
├── ParkingLotDemo.java
│
├── core/
│   ├── ParkingLot.java
│   ├── ParkingFloor.java
│   ├── ParkingSpot.java
│   └── ParkingTicket.java
│
├── vehicle/
│   ├── Vehicle.java
│   ├── Car.java
│   ├── Bike.java
│   └── Truck.java
│
├── enums/
│   ├── VehicleSize.java
│   ├── VehicleType.java
│   ├── SpotType.java
│   ├── SpotStatus.java
│   └── TicketStatus.java
│
├── fee/
│   ├── FeeStrategy.java
│   └── impl/
│       ├── HourlyFeeStrategy.java
│       ├── FlatRateFeeStrategy.java
│       └── VehicleBasedFeeStrategy.java
│
├── factory/
│   └── VehicleFactory.java
│
└── exception/
    ├── ParkingLotFullException.java
    └── InvalidTicketException.java
```

---

## Class Responsibilities

**ParkingLot**
> Singleton. Coordinates vehicle entry and exit across all floors

**ParkingFloor**
> Holds spots and finds the first available spot for a given vehicle

**ParkingSpot**
> Knows its own size and status, parks and unparks a vehicle

**ParkingTicket**
> Immutable data holder — stores entry time, vehicle, and assigned spot

**Vehicle**
> Abstract base — carries license plate, size, and type

**VehicleFactory**
> Static factory — creates the right vehicle subclass by type

**FeeStrategy**
> Interface contract — one method to calculate fee from a ticket

**HourlyFeeStrategy**
> Implements flat hourly rate for all vehicles

**FlatRateFeeStrategy**
> Implements fixed one-time charge regardless of duration

**VehicleBasedFeeStrategy**
> Implements tiered rate — different price per vehicle size

---

## Vehicle and Spot Mapping

**Bike** — size `SMALL` — parks in `SMALL` spots only

**Car** — size `MEDIUM` — parks in `MEDIUM` spots only

**Truck** — size `LARGE` — parks in `LARGE` spots only

> A vehicle can only park in a spot that matches its exact size.

---

## Fee Strategies

**HourlyFeeStrategy**
> Formula: `ceil(hours) x ratePerHour` — use for simple flat hourly pricing

**FlatRateFeeStrategy**
> Formula: fixed amount always — use for daily pass or event parking

**VehicleBasedFeeStrategy**
> Formula: `ceil(hours) x rate[vehicleSize]` — use for tiered pricing by vehicle type

Default rates used in the Demo:

- Bike (SMALL) — $1.00 per hour
- Car (MEDIUM) — $3.00 per hour
- Truck (LARGE) — $5.00 per hour

> Minimum charge is always 1 hour even if parked for less.

---

## How to Run

**Prerequisites** — Java JDK 8 or above

Verify your Java installation:
```cmd
java -version
```

**Compile:**
```cmd
javac  ParkingLotDemo.java 
```

**Run:**
```cmd
java  ParkingLotDemo
```

---

## Sample Output
```
================================
       INITIAL AVAILABILITY
================================
--- Parking Lot Availability ---
Floor 1 -> 5/5 spots available
Floor 2 -> 5/5 spots available

================================
          PARKING VEHICLES
================================
[PARKED]   -> Ticket[...] Vehicle=BIKE-001  spot=F1-S01 status=ACTIVE
[PARKED]   -> Ticket[...] Vehicle=BIKE-002  spot=F1-S02 status=ACTIVE
[PARKED]   -> Ticket[...] Vehicle=CAR-001   spot=F1-M01 status=ACTIVE
[PARKED]   -> Ticket[...] Vehicle=CAR-002   spot=F1-M02 status=ACTIVE
[PARKED]   -> Ticket[...] Vehicle=TRUCK-001 spot=F1-L01 status=ACTIVE

================================
    AVAILABILITY AFTER PARKING
================================
Floor 1 -> 0/5 spots available
Floor 2 -> 5/5 spots available

================================
         UNPARKING VEHICLES
================================
[UNPARKED] -> Ticket[...] Vehicle=BIKE-001  spot=F1-S01 status=COMPLETED
[FEE]      -> $1.00
[UNPARKED] -> Ticket[...] Vehicle=CAR-001   spot=F1-M01 status=COMPLETED
[FEE]      -> $3.00
[UNPARKED] -> Ticket[...] Vehicle=TRUCK-001 spot=F1-L01 status=COMPLETED
[FEE]      -> $5.00

================================
         EDGE CASES
================================
[ERROR] -> Ticket not found: FAKE-TICKET-999
[ERROR] -> Ticket already COMPLETED: ...
[ERROR] -> No available spot for vehicle size: SMALL
```

---

## Edge Cases Handled

**Parking lot is full**
> Throws `ParkingLotFullException` with the vehicle size that could not be accommodated

**Invalid ticket on exit**
> Throws `InvalidTicketException` with the ticket ID that was not found

**Already used ticket**
> Checks `TicketStatus.COMPLETED` before processing — rejects reuse

**Vehicle size mismatch**
> `canFitVehicle()` inside `ParkingSpot` rejects a vehicle of wrong size

**Concurrent access**
> `synchronized` keyword on `parkVehicle()` and `unparkVehicle()` prevents race conditions

**Spot under maintenance**
> `SpotStatus.MAINTENANCE` spots are skipped automatically during spot search

---

## Author

Built as part of Low-Level Design practice following real-world system design principles.

---

## License

This project is open source and available under the [MIT License](LICENSE).
