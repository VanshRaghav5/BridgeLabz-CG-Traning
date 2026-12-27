# BridgeLabz CG Training

Daily Java practice from the BridgeLabz CG training program. Each day's folder holds the exercises attempted on that date, with every program solving one scenario-style problem statement on its own.

## Repository Overview

- Language: Java
- Training Dates: 18 December 2026, 19 December 2026, 20 December 2026, 21 December 2026, 22 December 2026, 23 December 2026, 24 December 2026, 27 December 2026, 28 December 2026, 29 December 2026, 30 December 2026, and 31 December 2026
- Questions Solved: 23 out of 23 assigned (Day 1: 4 of 4, Day 2: 4 of 4, Day 3: 4 of 4, Day 4: 3 of 3, Day 5: 3 of 3, Day 6: 5 of 5)

## EJET Practice.AI Activities

### Practice Test — 20 December 2026

Took a practice test on EJET Practice.AI.

### Practice Test — 27 December 2026

Took a practice test on EJET Practice.AI.

### Review — 28 December 2026

Reviewed the EJET Practice.AI platform.

### Practice — 29 December 2026

Completed practice on the EJET Practice.AI platform.

### Power Skill Session — 30 December 2026

Took a power skill session.

### EJET Review Test — 31 December 2026

Took the EJET review test.

Repository link: [VanshRaghav5/BridgeLabz-CG-Traning](https://github.com/VanshRaghav5/BridgeLabz-CG-Traning)

---

## Day 1 — 18 December 2026

Questions solved on this day: 4

### 1. Annual Personal Income Tax Calculator

**File:** [Day1/taxcalculator.java](./Day1/taxcalculator.java)

Calculates annual tax using India's progressive tax bands and adds a 4% health-and-education cess.

**Problem Description:**

At Summit Advisory, tax consultant Priya prepares quick annual tax estimates for salaried clients. Under a four-band progressive schedule, income up to Rs 300,000 is tax-free (0%), income between Rs 300,001 and Rs 700,000 pays 5%, income between Rs 700,001 and Rs 1,200,000 pays 10%, and every Rupee above Rs 1,200,000 pays 15%. A 4% health-and-education cess applies on top of the calculated base tax.

Compute the exact base tax, 4% cess, total annual tax, and net take-home income for a client earning Rs 1,400,000.

**Tax Bands:**
- Rs 0 - Rs 300,000: 0%
- Rs 300,001 - Rs 700,000: 5%
- Rs 700,001 - Rs 1,200,000: 10%
- Above Rs 1,200,000: 15%

**Sample Input:** Rs 1,400,000

**Sample Output:**
```
Base Tax: Rs 100000.0
Cess (4%): Rs 4000.0
Total Tax: Rs 104000.0
Net Take-Home Income: Rs 1296000.0
```

### 2. Freight Cargo Tariff Calculator

**File:** [Day1/cargotariff.java](./Day1/cargotariff.java)

Calculates a freight tariff by combining the selected zone rate, weight-based heavy-load surcharge, hazardous cargo fee, and optional priority multiplier.

**Problem Description:**

At Continental Haulage, dispatchers price shipments using destination zone ('N' = North Rs 12/kg, 'S' = South Rs 15/kg, 'E' = East Rs 18/kg, 'W' = West Rs 14/kg). Shipments weighing over 50 kg carry a 10% heavy-load handling fee, and hazardous cargo adds a flat Rs 500.00 safety escort surcharge. Finally, priority overnight service multiplies the combined charge by 1.25.

Calculate the full tariff for a 60 kg hazardous priority shipment heading to Zone 'E'.

**Zone Rates:**
- N (North): Rs 12/kg
- S (South): Rs 15/kg
- E (East): Rs 18/kg
- W (West): Rs 14/kg

**Additional Rules:**
- Shipments above 50 kg receive a heavy-load fee of 10% of the zone base charge
- Hazardous cargo receives a flat Rs 500 fee
- Priority shipments multiply the combined charge by 1.25

**Sample Input:** Zone `E`, weight `60 kg`, hazardous `Yes`, priority `Yes`

**Sample Output:**
```
Zone Base Charge: Rs 1080.0
Heavy Fee: Rs 108.0
Hazard Escort Fee: Rs 500.0
Priority Total: Rs 2110.0
```

### 3. Calendar Next-Day Rollover Calculator

**File:** [Day1/rollovercalculator.java](./Day1/rollovercalculator.java)

Accepts a date in `DD-MM-YYYY` format and prints the next calendar date. It handles 30-day months, 31-day months, February, and December-to-January rollover.

**Problem Description:**

Before sending scheduled reminder letters at Meridian Bank, clerk Vikram checks what tomorrow's exact calendar date will be from any given day, month, and year—correctly rolling over 30-day months, 31-day months, leap-year February (29 days vs 28 days), and December 31 into January 1 of the next year.

Compute tomorrow's exact date starting from 28-02-2024 and verify it rolls smoothly to 29-02-2024.

**Rules:**
- Month Length Rule: Handle 31-day months, 30-day months, and leap-aware February
- Year Rollover: December 31 moves to 01-01 of (year + 1)

**Sample Input:** `28-02-2024`

**Sample Output:**
```
Next Date: 29-02-2024
```

### 4. Clock Angle Calculator

**File:** [Day1/clockangle.java](./Day1/clockangle.java)

Calculates the smaller angle between the hour and minute hands of an analog clock.

**Problem Description:**

At Heritage Clockmakers, apprentice Karan checks the accuracy of large lobby analog clocks by calculating the smaller angle in degrees between the hour hand and the minute hand at any given time (such as 3:30).

Remember the minute hand moves 6 degrees per minute, while the hour hand moves 30 degrees per hour plus 0.5 degrees per minute. Report the smaller angle (0 to 180 degrees).

**Hand Position Rules:**
- Minute hand: 6 degrees per minute
- Hour hand: 30 degrees per hour + 0.5 degrees per minute
- Final angle: smaller angle in the range 0 - 180 degrees

**Sample Input:** `3:30`

**Sample Output:**
```
Smaller Hand Angle at 3:30 -> 75.0 degrees
```

---

## Day 2 — 19 December 2026

Questions solved on this day: 4

### 5. Loan Approval Risk Screener

**File:** [Day2/loanapprovalriskscreener.java](./Day2/loanapprovalriskscreener.java)

Classifies a loan application using credit score, annual income, and debt-to-income ratio.

**Problem Description:**

At ApexCredit Bank, credit officers review three applicant numbers before quoting interest rates: credit score (0-900), annual income, and monthly debt-to-income percentage. Approval rules: score < 600 is Rejected; score 600-749 with debt <= 35% and income >= Rs 400,000 is 'Approved (Standard 11.5%)'; score >= 750 with debt <= 40% is 'Approved (Prime 9.0%)'; all other combinations require 'Manual Review'.

Screen an applicant with score 780, income Rs 900,000, and debt ratio 32%.

**Priority Screening Rules:**
1. Reject if credit score < 600
2. Approve at Prime 9.0% if score >= 750 and debt <= 40%
3. Approve at Standard 11.5% if score 600-749, debt <= 35%, and income >= Rs 400,000
4. Manual Review for all remaining combinations

**Sample Input:** Credit Score: `780`, Annual Income: `Rs 900000`, Debt Ratio: `32%`

**Sample Output:**
```
Loan Decision: Approved (Prime 9.0%)
```

### 6. Quadratic Roots and Nature Finder

**File:** [Day2/rootnatureandvaluefinder.java](./Day2/rootnatureandvaluefinder.java)

Accepts coefficients `a`, `b`, and `c` for `ax² + bx + c = 0`, calculates the discriminant, and determines the nature of the roots.

**Problem Description:**

Engineering tutor Kabir checks quick quadratic test problems of the form ax² + bx + c = 0 (like a=1, b=-5, c=6). Computing the discriminant (b² - 4ac) immediately tells whether two distinct real roots exist (> 0), one repeated real root exists (== 0), or no real roots exist (< 0).

Compute and print the discriminant, root nature, and exact real roots to two decimal places when available.

**Discriminant Rules:**
- D = b² - 4ac (with a ≠ 0)
- D > 0: Two distinct real roots
- D = 0: One repeated real root
- D < 0: Complex / no real roots

**Sample Input:** Coefficients: `a = 1`, `b = -5`, `c = 6`

**Sample Output:**
```
Discriminant: 1.00 | Nature: Two Real Roots
Root 1: 3.00
Root 2: 2.00
```

### 7. Hotel Room Tariff Calculator

**File:** [Day2/hotelroomtariff.java](./Day2/hotelroomtariff.java)

The problem statement for this exercise defines the following room and surcharge rules.

**Problem Description:**

At LakeView Resort, room types charge nightly base rates: 'S' Standard Rs 2,500, 'D' Deluxe Rs 4,000, and 'U' Suite Rs 7,000. Peak-season bookings add 25% onto base, weekend nights add Rs 500 per night, and optional breakfast adds Rs 350 per night.

Estimate the 3-night total bill for a Peak-season Weekend Deluxe room with breakfast.

**Room Types:**
- S (Standard): Rs 2,500 per night
- D (Deluxe): Rs 4,000 per night
- U (Suite): Rs 7,000 per night

**Additional Charges:**
- Peak season: 25% uplift on the room base rate
- Weekend: Rs 500 per night
- Breakfast: Rs 350 per night
- Multiply the final nightly rate by the number of nights

**Sample Input:** Room: `D`, Nights: `3`, Peak Season: `Yes`, Weekend: `Yes`, Breakfast: `Yes`

**Sample Output:**
```
Nightly Rate: Rs 5850.00
3-Night Total: Rs 17550.00
```

### 8. Warehouse Rectangle Overlap Checker

**File:** [Day2/overlaprectanglechecker.java](./Day2/overlaprectanglechecker.java)

Detects whether two axis-aligned rectangles overlap and computes the overlapping area.

**Problem Description:**

At MegaBay Storage, floor planner Sanjay verifies whether two reserved rectangular floor zones overlap on the ground map. Zone 1 spans bottom-left (0,0) to top-right (5,5), while Zone 2 spans (3,3) to (8,8). Two rectangles fail to overlap only when one sits completely left, right, above, or below the other.

Check both zones and also report the overlapping area in square meters if they collide.

**Overlap Detection Rules:**
- Overlap width = min(x2, x4) - max(x1, x3)
- Overlap height = min(y2, y4) - max(y1, y3)
- Overlap exists when width > 0 AND height > 0
- Overlap area = width × height

**Sample Input:** Zone 1: `(0,0) to (5,5)`, Zone 2: `(3,3) to (8,8)`

**Sample Output:**
```
Zones Overlap: Yes | Overlap Area: 4 sq.m
```

---

## Day 3 — 21 December 2026

Questions solved on this day: 4

### 9. Smart Thermostat Seasonal Energy Mode Selector

**File:** [Day3/energymodeselector.java](./Day3/energymodeselector.java)

Selects an air-conditioning mode by season and indoor temperature.

**Problem Description:**

At GreenTower Offices, the facility panel selects an air-conditioning mode from the season (`S` for Summer, `W` for Winter) and the current room temperature in Celsius. In Summer, temperatures above 28°C trigger `High Cool`, 23°C to 28°C trigger `Eco Cool`, and temperatures below 23°C trigger `Fan Only`. In Winter, temperatures below 16°C trigger `High Heat`, 16°C to 22°C trigger `Eco Heat`, and temperatures above 22°C trigger `Fan Only`.

Determine the active mode for Summer at 26°C and display the recommended target temperature.

**Season and Temperature Rules:**
- Summer: above 28°C -> `High Cool`
- Summer: 23°C to 28°C -> `Eco Cool`
- Summer: below 23°C -> `Fan Only`
- Winter: below 16°C -> `High Heat`
- Winter: 16°C to 22°C -> `Eco Heat`
- Winter: above 22°C -> `Fan Only`

**Sample Input:** Season: `S` (Summer), Room Temp: `26°C`

**Sample Output:**
```
Season: Summer | Temp: 26 C -> Mode: Eco Cool
```

### 10. Combined Access Rights Checker

**File:** [Day3/accessrightschecker.java](./Day3/accessrightschecker.java)

Decodes a numeric permission mask and reports View, Edit, and Delete access independently.

**Problem Description:**

At ArchiveVault, compact numeric permission masks encode three rights: 1 means View, 2 means Edit, and 4 means Delete. Permission code 5 combines View and Delete. Test permission code 5 against each right independently and report whether it grants each one.

**Flag Weights:**
- View: 1
- Edit: 2
- Delete: 4

**Sample Input:** Permission Code: `5`

**Sample Output:**
```
View: Yes | Edit: No | Delete: Yes
```

### 11. University Ending Score and Honors Standing Converter

**File:** [Day3/endingscorehonorstandingconverter.java](./Day3/endingscorehonorstandingconverter.java)

Converts three subject marks into a percentage and 10-point score, then determines the academic standing.

**Problem Description:**

At Meridian Institute, the ending standing combines three subject marks out of 100 into a percentage and converts that percentage to a 10-point score. A score of 8.5 or above earns `First Division with Distinction` only when every subject mark is at least 50. A score of 6.0 or above earns `First Division`, a score of 4.0 or above earns `Pass`, and scores below 4.0 or any subject below 40 earn `Fail`.

Evaluate subject marks 92, 88, and 90.

**Standing Rules:**
- Any subject below 40: `Fail`
- 10-point score at least 8.5 and every subject at least 50: `First Division with Distinction`
- 10-point score at least 6.0: `First Division`
- 10-point score at least 4.0: `Pass`
- Otherwise: `Fail`

**Sample Input:** Marks: `92, 88, 90`

**Sample Output:**
```
Percentage: 90.00% | Score: 9.00/10 | Standing: First Division with Distinction
```

### 12. Water Supply Meter Tiered Commercial Bill

**File:** [Day3/watersupplybill.java](./Day3/watersupplybill.java)

Calculates a commercial water bill using progressive usage slabs, with a conservation rebate or high-usage levy when applicable.

**Problem Description:**

At CityWater, shops are billed in kiloliters across three progressive slabs: the first 20 kL cost Rs 15 per kL, the next 30 kL cost Rs 28 per kL, and usage above 50 kL costs Rs 42 per kL. Shops using fewer than 15 kL receive a Rs 100 conservation rebate, while shops using more than 60 kL pay a 12% water-stress levy on the usage charge.

Calculate the bill for a restaurant consuming 65 kL.

**Billing Rules:**
- First 20 kL: Rs 15 per kL
- Next 30 kL: Rs 28 per kL
- Above 50 kL: Rs 42 per kL
- Below 15 kL: deduct Rs 100
- Above 60 kL: add 12% levy on usage charge

**Sample Input:** Usage: `65 kL`

**Sample Output:**
```
Usage Charge: Rs 1770.00 | Levy (12%): Rs 212.40 | Total: Rs 1982.40
```

---

## Day 4 — 22 December 2026

Questions solved on this day: 3

### 13. Spiral Clockwise Warehouse Shelf Walk

**File:** [Day4/spiralclockwiseshelfwalk.java](./Day4/spiralclockwiseshelfwalk.java)

Traverses a 3x3 warehouse shelf grid in a clockwise inward spiral.

**Problem Description:**

Inside a 3-by-3 square shelf grid, inventory drone Zippy inspects every bin along a clockwise inward spiral: the top row from left to right, the right column from top to bottom, the bottom row from right to left, and the left column from bottom to top. The boundary values narrow inward until the center cell is visited.

Print the spiral order for `[[1,2,3],[4,5,6],[7,8,9]]`.

**Traversal Rules:**
- Top row: left to right, then shrink the top boundary
- Right column: top to bottom, then shrink the right boundary
- Bottom row: right to left, then shrink the bottom boundary
- Left column: bottom to top, then shrink the left boundary

**Sample Input:**
```
3x3 Grid: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
```

**Sample Output:**
```
Spiral Order: [1, 2, 3, 6, 9, 8, 7, 4, 5]
```

### 14. Train Arrival 24-Hour Time Addition

**File:** [Day4/trainarrivaltimeaddition.java](./Day4/trainarrivaltimeaddition.java)

Adds a travel duration in minutes to a 24-hour departure time and calculates any day rollover.

**Problem Description:**

Station announcer Meera adds a train's travel duration to its departure time to announce the exact arrival clock time. Starting at 22:45 with a 195-minute journey, convert both values to total minutes, calculate the number of full days crossed, and format the remaining arrival time.

**Calculation Rules:**
- Convert departure time to total minutes: `(hour * 60) + minute`
- Add the travel duration
- Divide by 1440 to calculate full days ahead
- Use the remaining minutes to determine arrival hour and minute

**Sample Input:** Departure: `22:45`, Travel Duration: `195 minutes`

**Sample Output:**
```
Arrival Time: 02:00 (+1 day)
```

### 15. Parcel Delivery Priority Lane Score Assigner

**File:** [Day4/parceldeliverypriority.java](./Day4/parceldeliverypriority.java)

Calculates an additive parcel priority score and assigns an urgency tier.

**Problem Description:**

Before morning dispatch, supervisor Rakesh assigns shipment priority points: fragile adds 40, perishable adds 50, express adds 30, and distance over 200 km adds 20. A score of at least 80 is `Tier-1 Urgent`, a score from 40 to 79 is `Tier-2 Fast`, and a score below 40 is `Tier-3 Standard`.

Evaluate a fragile, express, 250 km parcel that is not perishable.

**Priority Rules:**
- Fragile: +40 points
- Perishable: +50 points
- Express: +30 points
- Distance over 200 km: +20 points
- Score >= 80: `Tier-1 Urgent`
- Score 40-79: `Tier-2 Fast`
- Score < 40: `Tier-3 Standard`

**Sample Input:** Fragile: `Yes`, Perishable: `No`, Express: `Yes`, Distance: `250 km`

**Sample Output:**
```
Priority Score: 90 | Tier: Tier-1 Urgent
```

---

## Day 5 — 23 December 2026

Questions solved on this day: 3

### 16. Grid 90-Degree Clockwise Floor Plan Rotator

**File:** [Day5/clockwisefloorplanrotator.java](./Day5/clockwisefloorplanrotator.java)

Rotates a square grid 90 degrees clockwise using a main-diagonal transpose followed by reversal of each row.

**Problem Description:**

Architect Diya rotates a 3-by-3 floor-plan grid exactly 90 degrees clockwise so the top entrance faces right. The grid is first transposed across the main diagonal and then each row is reversed left to right.

**Rotation Rules:**
- Transpose the grid across the main diagonal
- Reverse each row from left to right
- Print the resulting rows

**Sample Input:**
```
Original: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
```

**Sample Output:**
```
Rotated 90 Clockwise:
[7, 4, 1]
[8, 5, 2]
[9, 6, 3]
```

### 17. Terrain Map Saddle-Point Lookout Spotter

**File:** [Day5/terrainmapspotter.java](./Day5/terrainmapspotter.java)

Finds a saddle point that is the minimum in its row and the maximum in its column.

**Problem Description:**

Hiker Arjun searches a 3-by-3 elevation grid for a saddle lookout. Each row minimum is checked to determine whether that exact cell is also the maximum value in its column.

**Saddle-Point Rules:**
- The cell must be the minimum value in its row
- The cell must be the maximum value in its column
- Print the value and 1-based row/column position

**Sample Input:**
```
Grid: [[3, 7, 8], [9, 11, 13], [15, 16, 17]]
```

**Sample Output:**
```
Saddle Point: 15 at (Row 3, Col 1)
```

### 18. Number Triangle Pascal Rows Builder

**File:** [Day5/pascalrowbuilder.java](./Day5/pascalrowbuilder.java)

Constructs Pascal's number triangle for a requested number of rows.

**Problem Description:**

Math teacher Anita draws symmetrical rows of Pascal's counting triangle. Every row begins and ends with 1, while each inner value equals the sum of the two values directly above it.

**Triangle Rules:**
- Every row starts and ends with 1
- Inner entry `(r, c)` equals `(r-1, c-1) + (r-1, c)`

**Sample Input:**
```
Rows: 5
```

**Sample Output:**
```
1
1 1
1 2 1
1 3 3 1
1 4 6 4 1
```

---

## Day 6 — 24 December 2026

Questions solved on this day: 5

### 19. Daily Profit Best Unbroken Streak Total

**File:** [Day6/unbrokenstreaktotal.java](./Day6/unbrokenstreaktotal.java)

Finds the largest sum across any contiguous run of daily profit/loss values using a running streak and an all-time peak.

**Problem Description:**

Shop owner Harish records daily net profit/loss across 8 bumpy days: `[-2, 1, -3, 4, -1, 2, 1, -5]` hundreds. He wants the highest combined total earned across any single unbroken run of consecutive days.

**Streak Rules:**
- Extend or restart: choose the current day alone or the running streak plus the current day
- Track the maximum streak total seen

**Sample Input:**
```
Daily Profit/Loss: [-2, 1, -3, 4, -1, 2, 1, -5]
```

**Sample Output:**
```
Best Unbroken Streak Total: 6
```

### 20. Grid Row-Zero Cleaner

**File:** [Day6/gridrowcleaner.java](./Day6/gridrowcleaner.java)

Zeros every row and column containing an original zero in a grid using separate recording and cleaning passes.

**Problem Description:**

At GridLogic, a status sheet flags failed sectors with 0. Whenever an original 0 appears, its entire row and column must become zero without a cascading pass changing the original marker set.

**Two-Pass Rules:**
- Record all rows containing an original 0
- Record all columns containing an original 0
- Apply zeroing in a second pass

**Sample Input:**
```
Grid: [[1, 1, 1], [1, 0, 1], [1, 1, 1]]
```

**Sample Output:**
```
[1, 0, 1]
[0, 0, 0]
[1, 0, 1]
```

### 21. Stock Price Single Buy-Then-Sell Best Profit

**File:** [Day6/stockbestprofit.java](./Day6/stockbestprofit.java)

Finds the maximum profit from one buy followed by one later sell, also reporting the selected buying and selling prices.

**Problem Description:**

Investor Neha reviews daily share prices and may buy on one day and sell strictly later. The solution tracks the lowest buying price seen and compares every later day's potential profit.

**Trading Rules:**
- The sell must occur after the buy
- Update the minimum price before calculating later profits
- Return zero profit when no profitable trade exists

**Sample Input:**
```
Daily Prices (Rs): [70, 15, 50, 30, 65, 40]
```

**Sample Output:**
```
Best Trade Profit: Rs 50 (Buy @ Rs 15, Sell @ Rs 65)
```

### 22. Number Line Longest Consecutive Run Spotter

**File:** [Day6/longestconsecutiverun.java](./Day6/longestconsecutiverun.java)

Sorts badge numbers and counts the longest consecutive whole-number run while ignoring duplicate values.

**Problem Description:**

Race coordinator Vikram receives mixed finish-badge numbers and needs the length of the longest consecutive sequence. Duplicate badges do not break or expand a streak.

**Run Rules:**
- Sort or inspect the numbers in increasing order
- Ignore duplicate values
- Count only consecutive `value + 1` steps

**Sample Input:**
```
Badge Numbers: [100, 4, 200, 1, 3, 2]
```

**Sample Output:**
```
Longest Consecutive Run Length: 4
```

### 23. Hollow Symmetrical Diamond Star Frame Printer

**File:** [Day6/hollowdiamondprinter.java](./Day6/hollowdiamondprinter.java)

Prints a centered hollow diamond whose upper and lower halves mirror around the widest row.

**Problem Description:**

Craft fair designer Maya stencils a 7-row symmetrical hollow diamond. It widens from the top to the middle row and then mirrors back to a single star.

**Diamond Rules:**
- Half-height `4` produces 7 rows
- Print a star at the left and right borders
- Leave the inner cells blank

**Sample Input:**
```
Half Height: 4
```

**Sample Output:**
```
   *
  * *
 *   *
*     *
 *   *
  * *
   *
```

---

## How to Run

Run each program from the repository root.

```powershell
javac Day1\taxcalculator.java
java Day1.taxcalculator
```

Replace the class name and folder with the exercise you want to run:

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

javac Day2\hotelroomtariff.java
java Day2.hotelroomtariff

javac Day2\overlaprectanglechecker.java
java Day2.overlaprectanglechecker

javac Day3\energymodeselector.java
java Day3.energymodeselector

javac Day3\accessrightschecker.java
java Day3.accessrightschecker

javac Day3\endingscorehonorstandingconverter.java
java Day3.endingscorehonorstandingconverter

javac Day3\watersupplybill.java
java Day3.watersupplybill

javac Day4\spiralclockwiseshelfwalk.java
java Day4.spiralclockwiseshelfwalk

javac Day4\trainarrivaltimeaddition.java
java Day4.trainarrivaltimeaddition

javac Day4\parceldeliverypriority.java
java Day4.parceldeliverypriority

javac Day5\clockwisefloorplanrotator.java
java Day5.clockwisefloorplanrotator

javac Day5\terrainmapspotter.java
java Day5.terrainmapspotter

javac Day5\pascalrowbuilder.java
java Day5.pascalrowbuilder

javac Day6\unbrokenstreaktotal.java
java Day6.unbrokenstreaktotal

javac Day6\gridrowcleaner.java
java Day6.gridrowcleaner

javac Day6\stockbestprofit.java
java Day6.stockbestprofit

javac Day6\longestconsecutiverun.java
java Day6.longestconsecutiverun

javac Day6\hollowdiamondprinter.java
java Day6.hollowdiamondprinter
```

## Author

**Vansh Raghav**

GitHub: [@VanshRaghav5](https://github.com/VanshRaghav5)
