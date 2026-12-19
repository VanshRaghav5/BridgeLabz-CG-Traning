Day 1 (18-12-2026)
--------------------------------------------------------------------------------------------------------------------------------------------------
Q1-  Annual Personal Income Tax Progressive Slab Calculator
        Scenario
        At Summit Advisory, tax consultant Priya prepares quick annual tax estimates for salaried clients. Under a four-band progressive schedule, income up to Rs 300000 is tax-free (0%), income between Rs 300001 and Rs 700000 pays 5%, income between Rs 700001 and Rs 1200000 pays 10%, and every Rupee above Rs 1200000 pays 15%. A 4% health-and-education cess applies on top of the calculated base tax.
        Compute the exact base tax, 4% cess, total annual tax, and net take-home income for a client earning Rs 1400000.00.
        Progressive Bands: 0-3L @ 0%, 3L-7L @ 5%, 7L-12L @ 10%, >12L @ 15%.
        Cess: Add 4% cess on the computed base tax.
        Report: Print base tax, cess, total tax, and net take-home income.
        Problem Requirement
        Calculate progressive income tax across four slabs, add 4% cess, and report net annual take-home pay.
        Sample Input
        Annual Taxable Income: Rs 1400000.00
        Sample Output
        Base Tax       : Rs 100000.00 Cess (4%)      : Rs 4000.00 Total Tax      : Rs 104000.00 Net Take-Home  : Rs 1296000.00

Q2-  Freight Cargo Multi-Zone Distance and Hazard Tariff
        Scenario
        At Continental Haulage, dispatchers price shipments using destination zone ('N' = North Rs 12/kg, 'S' = South Rs 15/kg, 'E' = East Rs 18/kg, 'W' = West Rs 14/kg). Shipments weighing over 50 kg carry a 10% heavy-load handling fee, and hazardous cargo adds a flat Rs 500.00 safety escort surcharge. Finally, priority overnight service multiplies the combined charge by 1.25.
        Calculate the full tariff for a 60 kg hazardous priority shipment heading to Zone 'E'.
        Zone Base: Multiply weight by zone rate (N:12, S:15, E:18, W:14).
        Surcharges: Add 10% of base if weight > 50 kg, then add Rs 500.00 if hazardous.
        Priority Multiplier: Multiply combined total by 1.25 when overnight priority is selected.
        Problem Requirement
        Compute total freight charge combining zone rate, heavy-load fee, hazard escort fee, and priority multiplier.
        Sample Input
        Zone: 'E' | Weight: 60 kg | Hazardous: Yes | Priority: Yes
        Sample Output
        Zone Base Charge  : Rs 1080.00 Heavy Fee (10%)   : Rs 108.00 Hazard Escort Fee : Rs 500.00 Priority Total    : Rs 2110.00

Q3-  Calendar Next-Day Date Rollover Calculator
        Scenario
        Before sending scheduled reminder letters at Meridian Bank, clerk Vikram checks what tomorrow's exact calendar date will be from any given day, month, and year—correctly rolling over 30-day months, 31-day months, leap-year February (29 days vs 28 days), and December 31 into January 1 of the next year.
        Compute tomorrow's exact date starting from 28-02-2024 and verify it rolls smoothly to 29-02-2024.
        Month Length Rule: Handle 31-day months, 30-day months, and leap-aware February.
        Year Rollover: December 31 moves to 01-01 of (year + 1).
        Problem Requirement
        Calculate the exact next calendar date accounting for month lengths, leap years, and year rollover.
        Sample Input
        Current Date: 28-02-2024
        Sample Output
        Next Date: 29-02-2024

Q4-  Clock Angle Between Hour and Minute Hands
        Scenario
        At Heritage Clockmakers, apprentice Karan checks the accuracy of large lobby analog clocks by calculating the smaller angle in degrees between the hour hand and the minute hand at any given time (such as 3:30).
        Remember the minute hand moves 6 degrees per minute, while the hour hand moves 30 degrees per hour plus 0.5 degrees per minute. Report the smaller angle (0 to 180 degrees).
        Hand Positions: Hour angle = (hour % 12) * 30 + minute * 0.5; minute angle = minute * 6.
        Smaller Angle: Absolute difference between hands, subtracting from 360 if above 180.
        Problem Requirement
        Compute the smaller angle in degrees between the hour and minute hands for a given hour and minute.
        Sample Input
        Time: 3:30
        Sample Output
        Smaller Hand Angle at 3:30 -> 75.0 degrees
        
--------------------------------------------------------------------------------------------------------------------------------------------------
Day 2 (19-12-2026)

--------------------------------------------------------------------------------------------------------------------------------------------------
Q5-  Three-Factor Loan Approval Risk Tier Screener
        Scenario
        At ApexCredit Bank, credit officers review three applicant numbers before quoting interest rates: credit score (0-900), annual income, and monthly debt-to-income percentage. Approval rules: score < 600 is Rejected; score 600-749 with debt <= 35% and income >= Rs 400000 is 'Approved (Standard 11.5%)'; score >= 750 with debt <= 40% is 'Approved (Prime 9.0%)'; all other combinations require 'Manual Review'.
        Screen an applicant with score 780, income Rs 900000, and debt ratio 32%.
        Priority Screening: Reject < 600 first; check Prime >= 750 with debt <= 40%; check Standard 600-749 with debt <= 35% and income >= 400000; else Manual Review.
        Verdict: Print full decision label.
        Problem Requirement
        Classify a loan application into Prime, Standard, Manual Review, or Rejected using three financial measures.
        Sample Input
        Credit Score: 780 | Annual Income: Rs 900000 | Debt Ratio: 32%
        Sample Output
        Loan Decision: Approved (Prime 9.0%)

Q6-  Quadratic Equation Roots Nature and Value Finder
        Scenario
        Engineering tutor Kabir checks quick quadratic test problems of the form ax^2 + bx + c = 0 (like a=1, b=-5, c=6). Computing the discriminant (bb - 4a*c) immediately tells whether two distinct real roots exist (> 0), one repeated real root exists (== 0), or no real roots exist (< 0).
        Compute and print the discriminant, root nature, and exact real roots to two decimal places when available.
        Discriminant: D = bb - 4a*c (with a != 0).
        Cases: D > 0 prints two roots; D == 0 prints one repeated root; D < 0 prints 'Complex (No Real Roots)'.
        Problem Requirement
        Classify the roots of a quadratic equation using its discriminant and display real root values when they exist.
        Sample Input
        Coefficients: a = 1, b = -5, c = 6
        Sample Output
        Discriminant: 1.00 | Nature: Two Real Roots Root 1: 3.00 | Root 2: 2.00