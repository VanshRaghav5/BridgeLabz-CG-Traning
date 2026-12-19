# BridgeLabz CG Training

A collection of Java practice programs completed during the BridgeLabz Campus Go (CG) training. The repository currently contains two days of exercises covering input/output, arithmetic, conditional logic, progressive calculations, loops, and date/time handling.

## Repository Overview

| Item | Details |
|---|---|
| Repository | [VanshRaghav5/BridgeLabz-CG-Traning](https://github.com/VanshRaghav5/BridgeLabz-CG-Traning) |
| Language | Java |
| Training Period | 18 December 2026 - 19 December 2026 |
| Total Exercises | 7 |
| Implemented Programs | 6 |
| Practice Skeleton | 1 |

## Day 1 - 18 December 2026

### 1. Annual Personal Income Tax Calculator

**File:** [Day1/taxcalculator.java](./Day1/taxcalculator.java)

Calculates annual tax using India's progressive tax bands and adds a 4% health-and-education cess.

| Taxable Income Band | Tax Rate |
|---|---:|
| Rs 0 - Rs 300,000 | 0% |
| Rs 300,001 - Rs 700,000 | 5% |
| Rs 700,001 - Rs 1,200,000 | 10% |
| Above Rs 1,200,000 | 15% |

**Sample input:** Rs 1,400,000

**Calculated result:**

```text
Base Tax: Rs 100000.0
Cess (4%): Rs 4000.0
Total Tax: Rs 104000.0
Net Take-Home Income: Rs 1296000.0
```

### 2. Freight Cargo Tariff Calculator

**File:** [Day1/cargotariff.java](./Day1/cargotariff.java)

Calculates a freight tariff by combining the selected zone rate, weight-based heavy-load surcharge, hazardous cargo fee, and optional priority multiplier.

| Zone | Rate per kg |
|---|---:|
| N - North | Rs 12 |
| S - South | Rs 15 |
| E - East | Rs 18 |
| W - West | Rs 14 |

Additional rules:

- Shipments above 50 kg receive a heavy-load fee of 10% of the zone base charge.
- Hazardous cargo receives a flat Rs 500 fee.
- Priority shipments multiply the combined charge by 1.25.

**Sample input:** Zone `E`, weight `60 kg`, hazardous `Yes`, priority `Yes`

**Calculated result:**

```text
Zone Base Charge: Rs 1080.0
Heavy Fee: Rs 108.0
Hazard Escort Fee: Rs 500.0
Priority Total: Rs 2110.0
```

### 3. Calendar Next-Day Rollover Calculator

**File:** [Day1/rollovercalculator.java](./Day1/rollovercalculator.java)

Accepts a date in `DD-MM-YYYY` format and prints the next calendar date. It handles 30-day months, 31-day months, February, and December-to-January rollover.

**Sample input:** `28-02-2024`

**Sample output:**

```text
Next Date: 29-02-2024
```

### 4. Clock Angle Calculator

**File:** [Day1/clockangle.java](./Day1/clockangle.java)

Calculates the smaller angle between the hour and minute hands of an analog clock.

- Minute hand: `6 degrees per minute`
- Hour hand: `30 degrees per hour + 0.5 degrees per minute`
- Final angle: smaller angle in the range `0 - 180 degrees`

**Sample input:** `3:30`

**Sample output:**

```text
Smaller Hand Angle at 3:30 -> 75.0 degrees
```

## Day 2 - 19 December 2026

### 5. Loan Approval Risk Screener

**File:** [Day2/loanapprovalriskscreener.java](./Day2/loanapprovalriskscreener.java)

Classifies a loan application using credit score, annual income, and debt-to-income ratio.

| Priority | Applicant Criteria | Decision |
|---|---|---|
| 1 | Credit score below 600 | Rejected |
| 2 | Credit score at least 750 and debt ratio at most 40% | Approved (Prime 9.0%) |
| 3 | Credit score 600-749, debt ratio at most 35%, and income at least Rs 400,000 | Approved (Standard 11.5%) |
| 4 | All remaining combinations | Manual Review Required |

**Sample input:** Score `780`, income `Rs 900000`, debt ratio `32%`

**Sample output:**

```text
Loan Decision: Approved (Prime 9.0%)
```

### 6. Quadratic Roots and Nature Finder

**File:** [Day2/rootnatureandvaluefinder.java](./Day2/rootnatureandvaluefinder.java)

Accepts coefficients `a`, `b`, and `c` for `ax² + bx + c = 0`, calculates the discriminant, and determines the nature of the roots.

| Discriminant | Root Nature |
|---|---|
| Greater than 0 | Two real roots |
| Equal to 0 | One repeated real root |
| Less than 0 | Complex / no real roots |

**Sample coefficients:** `a = 1`, `b = -5`, `c = 6`

**Sample output:**

```text
Discriminant: 1.00 | Nature: Two Real Roots
Root 1: 3.00
Root 2: 2.00
```

### 7. Hotel Room Tariff Calculator

**File:** [Day2/hotelroomtariff.java](./Day2/hotelroomtariff.java)

The problem statement for this exercise defines the following room and surcharge rules:

| Room Type | Base Nightly Rate |
|---|---:|
| S - Standard | Rs 2,500 |
| D - Deluxe | Rs 4,000 |
| U - Suite | Rs 7,000 |

Additional charges:

- Peak season: 25% uplift on the room base rate
- Weekend: Rs 500 per night
- Breakfast: Rs 350 per night
- Multiply the final nightly rate by the number of nights

**Sample case:** Deluxe room, 3 nights, peak season, weekend, breakfast

**Expected total:**

```text
Nightly Rate: Rs 5850.00
3-Night Total: Rs 17550.00
```

> **Status:** This file currently contains the problem description and class declaration only. The executable implementation is still pending.

## Repository Structure

```text
BridgeLabz-CG-Traning/
├── Day1/
│   ├── cargotariff.java
│   ├── clockangle.java
│   ├── rollovercalculator.java
│   └── taxcalculator.java
├── Day2/
│   ├── hotelroomtariff.java
│   ├── loanapprovalriskscreener.java
│   └── rootnatureandvaluefinder.java
└── readme.md
```

## How to Run

Run each program from the repository root.

```powershell
javac Day1\taxcalculator.java
java Day1.taxcalculator
```

Replace the class name and folder with the exercise you want to run.

```powershell
javac Day1\cargotariff.java
java Day1.cargotariff

javac Day1\rollovercalculator.java
java Day1.rollovercalculator

javac Day1\clockangle.java
java Day1.clockangle

javac Day2\loanapprovalriskscreener.java
java Day2.loanapprovalriskscreener

javac Day2\rootnatureandvaluefinder.java
java Day2.rootnatureandvaluefinder
```

## Concepts Practiced

- Java packages and `main` methods
- `Scanner`-based console input
- Arithmetic expressions and formatted output
- Ternary and nested conditional expressions
- Progressive slab calculations
- Discriminant-based logic
- Leap-year and date rollover rules
- Analog clock angle calculations
- Loan risk classification
- Ternary decision-making and priority-based rules

## Author

**Vansh Raghav**

- GitHub: [@VanshRaghav5](https://github.com/VanshRaghav5)
