# Siyafunda Community Library Management System

A Java console application for managing a community library's catalogue, members, loans, reservations and outstanding fees.

## Overview

Siyafunda LMS models common front-desk workflows for a small community library. It uses an object-oriented design with a shared `LibraryItem` abstraction and specialised `Book`, `DVD` and `Magazine` classes.

## Features

- Staff login with a three-attempt limit (PIN supplied through an environment variable)
- Add books, DVDs and magazines
- Register and manage library members
- Borrow and return library items
- Reserve eligible items
- Search the catalogue
- View library and overdue-loan reports
- Calculate late fees with item-specific rates and a maximum fee
- Record payments against outstanding member fees
- Validate user input and enforce borrowing rules

## Object-Oriented Design

- **Encapsulation:** class fields are private and accessed through methods
- **Abstraction:** `LibraryItem` defines shared item behaviour
- **Inheritance:** `Book`, `DVD` and `Magazine` extend `LibraryItem`
- **Polymorphism:** item-specific loan periods and late-fee calculations are implemented by subclasses
- **Interfaces:** `Reservable` defines reservation behaviour for eligible items
- **Collections:** `ArrayList` stores catalogue items, members and loan records

## Business Rules Demonstrated

- Adult members may have up to 5 active loans; junior members may have up to 3
- Members with outstanding fees above R50.00 cannot borrow another item
- DVD age restrictions are checked before a loan is created
- Late fees differ by item type and are capped at R100.00
- Junior-member late fees receive a 50% discount
- Items are only returned to the available state when no reservation is waiting

## Requirements

- Java Development Kit (JDK) 8 or later
- No third-party libraries are required

## Configure the Staff PIN

The application does not store a working staff PIN in source code. Configure it in your terminal before running the program.

**Windows PowerShell:**

```powershell
$env:SIYAFUNDA_STAFF_PIN = "choose-a-local-demo-pin"
```

**macOS / Linux:**

```bash
export SIYAFUNDA_STAFF_PIN="choose-a-local-demo-pin"
```

Use a local demonstration PIN only. Do not commit real credentials to the repository.

## Compile and Run

From the repository root:

```bash
javac -d out src/za/siyafunda/lms/*.java
java -cp out za.siyafunda.lms.LibraryApp
```

After setting the environment variable, enter the configured PIN when prompted.

## Project Structure

```text
Siyafunda-Library-Management-System/
├── src/
│   └── za/siyafunda/lms/
│       ├── Book.java
│       ├── DVD.java
│       ├── Library.java
│       ├── LibraryApp.java
│       ├── LibraryItem.java
│       ├── Loan.java
│       ├── Magazine.java
│       ├── Member.java
│       └── Reservable.java
├── .gitignore
└── README.md
```

## Sample Data and Privacy

The project starts with in-memory sample records for demonstration. Sample member names and phone numbers have been replaced with generic placeholders for this public portfolio version. Records are not persisted after the application closes.

## Limitations

This is a console-based academic project. It uses in-memory data and a demonstration login flow; it is not a production library platform and does not implement a database, multi-user authentication service or role-based access control.
