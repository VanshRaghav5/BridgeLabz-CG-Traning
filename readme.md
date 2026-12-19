# BridgeLabz CG Training

Daily Java practice from the BridgeLabz Campus Go (CG) training program. Each day's folder holds the exercises attempted on that date, with every program solving one scenario-style problem statement on its own.

## Repository Overview

- Language: Java
- Training Dates: 18 December 2026 and 19 December 2026
- Questions Solved: 6 out of 7 assigned (Day 1: 4 of 4, Day 2: 2 of 3)

Repository link: [VanshRaghav5/BridgeLabz-CG-Traning](https://github.com/VanshRaghav5/BridgeLabz-CG-Traning)

---

## Day 1 — 18 December 2026

Questions solved on this day: 4

### Annual Personal Income Tax Calculator

File: [Day1/taxcalculator.java](./Day1/taxcalculator.java)

Estimates annual tax under a four-band progressive schedule and adds a 4% health-and-education cess. Income up to Rs 3,00,000 is tax-free, the next Rs 4,00,000 slab pays 5%, the slab up to Rs 12,00,000 pays 10%, and everything above that pays 15%.

For a taxable income of Rs 14,00,000 the program prints a base tax of Rs 1,00,000, a cess of Rs 4,000, a total tax of Rs 1,04,000, and a net take-home income of Rs 12,96,000.

### Freight Cargo Tariff Calculator

File: [Day1/cargotariff.java](./Day1/cargotariff.java)

Prices a shipment from its destination zone rate (North Rs 12/kg, South Rs 15/kg, East Rs 18/kg, West Rs 14/kg), a 10% heavy-load fee above 50 kg, a flat Rs 500 hazardous-cargo escort fee, and a 1.25 priority multiplier for overnight service.

For a 60 kg hazardous priority shipment to Zone E it prints a zone base of Rs 1,080, a heavy fee of Rs 108, an escort fee of Rs 500, and a priority total of Rs 2,110.

### Calendar Next-Day Rollover Calculator

File: [Day1/rollovercalculator.java](./Day1/rollovercalculator.java)

Reads a date in `DD-MM-YYYY` and prints the next calendar date, rolling over 30-day and 31-day months, leap-aware February, and 31 December into 1 January of the next year. Entering `28-02-2024` prints `29-02-2024`.

### Clock Angle Calculator

File: [Day1/clockangle.java](./Day1/clockangle.java)

Finds the smaller angle between the hour and minute hands of an analog clock. The minute hand moves 6 degrees per minute and the hour hand moves 30 degrees per hour plus 0.5 degrees per minute; the result is folded into the 0-180 degree range. Entering `3:30` prints 75.0 degrees.

---

## Day 2 — 19 December 2026

Questions solved on this day: 2 (1 pending)

### Loan Approval Risk Screener

File: [Day2/loanapprovalriskscreener.java](./Day2/loanapprovalriskscreener.java)

Screens a loan application from three numbers: credit score, annual income, and debt-to-income ratio. A score below 600 is rejected outright, a score of 750 or more with debt at most 40% is approved at the Prime 9.0% rate, a score of 600-749 with debt at most 35% and income of at least Rs 4,00,000 is approved at the Standard 11.5% rate, and anything else goes to manual review.

For a score of 780, income of Rs 9,00,000, and a debt ratio of 32% it prints `Approved (Prime 9.0%)`.

### Quadratic Roots and Nature Finder

File: [Day2/rootnatureandvaluefinder.java](./Day2/rootnatureandvaluefinder.java)

Solves `ax² + bx + c = 0` by computing the discriminant. A positive discriminant prints two real roots, zero prints one repeated root, and a negative discriminant reports complex roots with no real values. It also guards against `a = 0` input.

For coefficients 1, -5, and 6 it prints a discriminant of 1.00 with roots 3.00 and 2.00.

### Hotel Room Tariff Calculator (pending)

File: [Day2/hotelroomtariff.java](./Day2/hotelroomtariff.java)

The exercise prices a hotel bill from room tier (Standard Rs 2,500, Deluxe Rs 4,000, Suite Rs 7,000), a 25% peak-season uplift, Rs 500 per weekend night, and Rs 350 per breakfast night, multiplied by the number of nights. A peak-season weekend Deluxe booking with breakfast over 3 nights should total Rs 17,550.

The file currently holds only the problem statement and an empty class, so the implementation is still to be written.

---

## How to Run

Compile and run any exercise from the repository root, replacing the folder and class name as needed:

```powershell
javac Day1\taxcalculator.java
java Day1.taxcalculator
```

The remaining programs follow the same pattern: `Day1.cargotariff`, `Day1.rollovercalculator`, `Day1.clockangle`, `Day2.loanapprovalriskscreener`, and `Day2.rootnatureandvaluefinder`.

## Author

Vansh Raghav — [@VanshRaghav5](https://github.com/VanshRaghav5)
