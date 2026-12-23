# BRIDGELABZ – CG TRAINING

# DAY 1 – 18/12/2026

## Problem Statement 1: Annual Personal Income Tax Progressive Slab Calculator

### Scenario

At Summit Advisory, tax consultant Priya prepares quick annual tax estimates for salaried clients. Under a four-band progressive schedule, income up to Rs 300000 is tax-free (0%), income between Rs 300001 and Rs 700000 pays 5%, income between Rs 700001 and Rs 1200000 pays 10%, and every Rupee above Rs 1200000 pays 15%. A 4% health-and-education cess applies on top of the calculated base tax.

Compute the exact base tax, 4% cess, total annual tax, and net take-home income for a client earning Rs 1400000.00.

**Progressive Bands:** 0-3L @ 0%, 3L-7L @ 5%, 7L-12L @ 10%, >12L @ 15%.

**Cess:** Add 4% cess on the computed base tax.

**Report:** Print base tax, cess, total tax, and net take-home income.

### Problem Requirement

Calculate progressive income tax across four slabs, add 4% cess, and report net annual take-home pay.

### Sample Input

Annual Taxable Income: Rs 1400000.00

### Sample Output

```text
Base Tax       : Rs 100000.00
Cess (4%)      : Rs 4000.00
Total Tax      : Rs 104000.00
Net Take-Home  : Rs 1296000.00
```

---

## Problem Statement 2: Freight Cargo Multi-Zone Distance and Hazard Tariff

### Scenario

At Continental Haulage, dispatchers price shipments using destination zone ('N' = North Rs 12/kg, 'S' = South Rs 15/kg, 'E' = East Rs 18/kg, 'W' = West Rs 14/kg). Shipments weighing over 50 kg carry a 10% heavy-load handling fee, and hazardous cargo adds a flat Rs 500.00 safety escort surcharge. Finally, priority overnight service multiplies the combined charge by 1.25.

Calculate the full tariff for a 60 kg hazardous priority shipment heading to Zone 'E'.

**Zone Base:** Multiply weight by zone rate (N:12, S:15, E:18, W:14).

**Surcharges:** Add 10% of base if weight > 50 kg, then add Rs 500.00 if hazardous.

**Priority Multiplier:** Multiply combined total by 1.25 when overnight priority is selected.

### Problem Requirement

Compute total freight charge combining zone rate, heavy-load fee, hazard escort fee, and priority multiplier.

### Sample Input

Zone: 'E' | Weight: 60 kg | Hazardous: Yes | Priority: Yes

### Sample Output

```text
Zone Base Charge  : Rs 1080.00
Heavy Fee (10%)   : Rs 108.00
Hazard Escort Fee : Rs 500.00
Priority Total    : Rs 2110.00
```

---

## Problem Statement 3: Calendar Next-Day Date Rollover Calculator

### Scenario

Before sending scheduled reminder letters at Meridian Bank, clerk Vikram checks what tomorrow's exact calendar date will be from any given day, month, and year—correctly rolling over 30-day months, 31-day months, leap-year February (29 days vs 28 days), and December 31 into January 1 of the next year.

Compute tomorrow's exact date starting from 28-02-2024 and verify it rolls smoothly to 29-02-2024.

**Month Length Rule:** Handle 31-day months, 30-day months, and leap-aware February.

**Year Rollover:** December 31 moves to 01-01 of (year + 1).

### Problem Requirement

Calculate the exact next calendar date accounting for month lengths, leap years, and year rollover.

### Sample Input

Current Date: 28-02-2024

### Sample Output

```text
Next Date: 29-02-2024
```

---

## Problem Statement 4: Clock Angle Between Hour and Minute Hands

### Scenario

At Heritage Clockmakers, apprentice Karan checks the accuracy of large lobby analog clocks by calculating the smaller angle in degrees between the hour hand and the minute hand at any given time (such as 3:30).

Remember the minute hand moves 6 degrees per minute, while the hour hand moves 30 degrees per hour plus 0.5 degrees per minute. Report the smaller angle (0 to 180 degrees).

**Hand Positions:** Hour angle = (hour % 12) * 30 + minute * 0.5; minute angle = minute * 6.

**Smaller Angle:** Absolute difference between hands, subtracting from 360 if above 180.

### Problem Requirement

Compute the smaller angle in degrees between the hour and minute hands for a given hour and minute.

### Sample Input

Time: 3:30

### Sample Output

```text
Smaller Hand Angle at 3:30 -> 75.0 degrees
```

---

# DAY 2 – 19/12/2026

## Problem Statement 5: Three-Factor Loan Approval Risk Tier Screener

### Scenario

At ApexCredit Bank, credit officers review three applicant numbers before quoting interest rates: credit score (0-900), annual income, and monthly debt-to-income percentage. Approval rules: score < 600 is Rejected; score 600-749 with debt <= 35% and income >= Rs 400000 is 'Approved (Standard 11.5%)'; score >= 750 with debt <= 40% is 'Approved (Prime 9.0%)'; all other combinations require 'Manual Review'.

Screen an applicant with score 780, income Rs 900000, and debt ratio 32%.

1. **Priority Screening:** Reject < 600 first; check Prime >= 750 with debt <= 40%; check Standard 600-749 with debt <= 35% and income >= 400000; else Manual Review.
2. **Verdict:** Print full decision label.

### Problem Requirement

Classify a loan application into Prime, Standard, Manual Review, or Rejected using three financial measures.

### Sample Input

Credit Score: 780 | Annual Income: Rs 900000 | Debt Ratio: 32%

### Sample Output

```text
Loan Decision: Approved (Prime 9.0%)
```

---

## Problem Statement 6: Quadratic Equation Roots Nature and Value Finder

### Scenario

Engineering tutor Kabir checks quick quadratic test problems of the form ax^2 + bx + c = 0 (like a=1, b=-5, c=6). Computing the discriminant (b*b - 4*a*c) immediately tells whether two distinct real roots exist (> 0), one repeated real root exists (== 0), or no real roots exist (< 0).

Compute and print the discriminant, root nature, and exact real roots to two decimal places when available.

1. **Discriminant:** D = b*b - 4*a*c (with a != 0).
2. **Cases:** D > 0 prints two roots; D == 0 prints one repeated root; D < 0 prints 'Complex (No Real Roots)'.

### Problem Requirement

Classify the roots of a quadratic equation using its discriminant and display real root values when they exist.

### Sample Input

Coefficients: a = 1, b = -5, c = 6

### Sample Output

```text
Discriminant: 1.00 | Nature: Two Real Roots
Root 1: 3.00 | Root 2: 2.00
```

---

## Problem Statement 7: Hotel Room Tariff With Season, Weekend & Breakfast Rules

### Scenario

At LakeView Resort, room types charge nightly base rates: 'S' Standard Rs 2500, 'D' Deluxe Rs 4000, and 'U' Suite Rs 7000. Peak-season bookings add 25% onto base, weekend nights add Rs 500 per night, and optional breakfast adds Rs 350 per night.

Estimate the 3-night total bill for a Peak-season Weekend Deluxe room with breakfast.

1. **Base & Season:** Apply 25% peak uplift directly onto the base nightly rate.
2. **Per-Night Extras:** Add Rs 500 weekend fee and Rs 350 breakfast fee per night, then multiply by total nights.

### Problem Requirement

Compute total multi-night hotel charges combining room tier, season uplift, weekend fee, and breakfast add-on.

### Sample Input

Room: 'D' | Nights: 3 | Peak Season: Yes | Weekend: Yes | Breakfast: Yes

### Sample Output

```text
Nightly Rate : Rs 5850.00
3-Night Total: Rs 17550.00
```

---

## Problem Statement 8: Warehouse Four-Corner Overlap Rectangle Checker

### Scenario

At MegaBay Storage, floor planner Sanjay verifies whether two reserved rectangular floor zones overlap on the ground map. Zone 1 spans bottom-left (0,0) to top-right (5,5), while Zone 2 spans (3,3) to (8,8). Two rectangles fail to overlap only when one sits completely left, right, above, or below the other.

Check both zones and also report the overlapping area in square meters if they collide.

**Overlap Area:** Compute overlap width = min(x2, x4) - max(x1, x3) and height = min(y2, y4) - max(y1, y3).

**Verdict:** Overlap exists when width > 0 AND height > 0.

### Problem Requirement

Detect whether two axis-aligned rectangles overlap and compute the overlap area.

### Sample Input

Zone 1: (0,0) to (5,5) | Zone 2: (3,3) to (8,8)

### Sample Output

```text
Zones Overlap: Yes | Overlap Area: 4 sq.m
```

---

# DAY 3 – 21/12/2026

## Problem Statement 9: Smart Thermostat Seasonal Energy Mode Selector

### Scenario

At GreenTower Offices, the facility panel selects an air-conditioning mode from season ('S' Summer, 'W' Winter) and current room temperature in Celsius. In Summer: >28 C triggers 'High Cool', 23-28 C triggers 'Eco Cool', <23 C triggers 'Fan Only'. In Winter: <16 C triggers 'High Heat', 16-22 C triggers 'Eco Heat', >22 C triggers 'Fan Only'.

Determine the active mode for Summer at 26 C and display recommended target temperature.

**Season Choice:** Branch cleanly on 'S' vs 'W'.

**Temp Thresholds:** Apply matching cooling/heating bands and display active mode.

### Problem Requirement

Select the thermostat operating mode from season letter and indoor temperature.

### Sample Input

Season: 'S' (Summer) | Room Temp: 26 C

### Sample Output

```text
Season: Summer | Temp: 26 C -> Mode: Eco Cool
```

---

## Problem Statement 10: Combined Access Rights Checker (View, Edit, Delete)

### Scenario

At ArchiveVault, compact numeric permission masks encode three rights inside one single number: 1 = View, 2 = Edit, and 4 = Delete. For example, permission code 5 combines View (1) and Delete (4).

Test permission code 5 against each right independently using paired number-flag checks and print Yes/No beside each right.

**Flag Weights:** View = 1, Edit = 2, Delete = 4.

**Separate Checks:** Report Yes or No for View, Edit, and Delete independently.

### Problem Requirement

Decode numeric permission flags (1=View, 2=Edit, 4=Delete) using paired number-flag checks.

### Sample Input

Permission Code: 5

### Sample Output

```text
Code 5 -> View: Yes | Edit: No | Delete: Yes
```

---

## Problem Statement 11: University Ending Score & Honors Standing Converter

### Scenario

At Meridian Institute, ending standing combines 3 numeric subject marks (out of 100) into a percentage, converts percentage to a 10-point score (percentage / 10.0), and checks honors: >= 8.5 earns 'First Division with Distinction' (only if every single subject mark is >= 50), >= 6.0 earns 'First Division', >= 4.0 earns 'Pass', and below 4.0 (or any subject < 40) earns 'Fail'.

Evaluate subject marks 92, 88, and 90 and display percentage, 10-point score, and ending standing.

**Subject Floor:** Any subject strictly below 40 forces 'Fail' regardless of average.

**Honors Floor:** Distinction requires 10-point score >= 8.5 AND every subject >= 50.

### Problem Requirement

Convert 3 subject marks to percentage, 10-point score, and academic standing obeying subject floors.

### Sample Input

Marks: 92, 88, 90

### Sample Output

```text
Percentage: 90.00% | Score: 9.00/10 | Standing: First Division with Distinction
```

---

## Problem Statement 12: Water Supply Meter Tiered Commercial Bill

### Scenario

CityWater bills shops in kiloliters: 0-20 kL @ Rs 15, 21-50 kL @ Rs 28, above 50 kL @ Rs 42. Shops using under 15 kL earn a Rs 100 conservation rebate; shops exceeding 60 kL pay a 12% water-stress levy on the usage charge.

Calculate the bill for a restaurant consuming 65 kL for the current month.

**1. Progressive Slabs:** First 20 @ Rs 15, next 30 @ Rs 28, remainder @ Rs 42.

**2. Rebate / Levy:** Under 15 kL deducts Rs 100; above 60 kL adds 12% levy on usage charge.

### Problem Requirement

Compute a commercial water bill across three progressive slabs plus rebate or high-usage levy.

### Sample Input

Usage: 65 kL

### Sample Output

Usage Charge: Rs 1770.00 | Levy (12%): Rs 212.40 | Total: Rs 1982.40

---


# Problem Statement 13: Exact Change Coin & Note Minimum Breakdown

### Scenario
At Central Metro Vending, customers insert large notes and expect exact change in the fewest Indian notes/coins from Rs 500, 200, 100, 50, 20, 10, 5, 2, and 1.

Compute change owed when a passenger pays Rs 2000 for a Rs 637 ticket and display the count of each note and coin handed back.

### Problem Details
**Change Owed:** Paid amount minus ticket fare.

**Greedy Division:** Divide and take remainder sequentially from Rs 500 down to Re 1.

### Problem Requirement
Calculate exact change from Rs 2000 minus Rs 637 broken into standard Rupee denominations.

### Sample Input
Paid: Rs 2000 | Ticket Fare: Rs 637

### Sample Output
Change Owed: Rs 1363 500x2 | 200x1 | 100x1 | 50x1 | 10x1 | 2x1 | 1x1

---

# Day 4 - 22/12/2026

## Problem Statement 14. Train Arrival Time Calculator (24-Hour Format)

**Scenario**

At Central Railway Station, announcer Meera needs to calculate the exact arrival time of an incoming train. Given its departure time in 24-hour HH:MM format and total journey duration in minutes, determine the arrival time and how many days later the train arrives.

**Task**

A train departs at 22:45 and has a journey duration of 195 minutes. Calculate its exact arrival time and day offset.

**Logic / Steps**

1. Convert the departure time into total minutes: `(hour * 60) + minute`.
2. Add the total travel duration.
3. Calculate days ahead using `totalMinutes / 1440`.
4. Calculate remaining minutes using `totalMinutes % 1440`.
5. Convert the remaining minutes back into hours and minutes.

**Problem Requirement**

Write a program to add travel duration to a given 24-hour departure time and correctly handle day rollover when the arrival time crosses midnight.

**Sample Input**

```text
Departure Time: 22:45
Travel Duration: 195 minutes
```

**Sample Output**

```text
Arrival Time: 02:00 (+1 day)
```
---
## Problem Statement 15: Parcel Delivery Priority Lane Score Assigner

### Scenario
Before morning dispatch, supervisor Rakesh computes a simple numeric priority rating: fragile adds +40 points, perishable adds +50 points, express adds +30 points, and distance over 200 km adds +20 points. Ratings >= 80 label 'Tier-1 Urgent', 40-79 label 'Tier-2 Fast', and <40 label 'Tier-3 Standard'.

Evaluate a fragile, express, 250 km parcel (non-perishable) and print its score and label.

### Problem Details
1. **Additive Points:** Fragile (+40), Perishable (+50), Express (+30), Distance > 200 km (+20).
2. **Tiers:** >=80 Urgent, >=40 Fast, <40 Standard.

### Problem Requirement
Sum conditional priority points for a shipment and assign its urgency tier.

### Sample Input
Fragile: Yes | Perishable: No | Express: Yes | Distance: 250 km

### Sample Output
Priority Score: 90 | Tier: Tier-1 Urgent

---

# Day 5 - 23/12/2026
## Problem Statement 16: Spiral Clockwise 3x3 Warehouse Shelf Walk

### Scenario
Inside a 3-by-3 square shelf grid ([[1,2,3],[4,5,6],[7,8,9]]), inventory drone Zippy inspects every bin strictly along a clockwise inward spiral—top row left-to-right, right column top-to-bottom, bottom row right-to-left, left column bottom-to-top, then the center cell.

Track top, bottom, left, and right boundaries narrowing inward until every cell has been visited once.

### Problem Details
1. **Boundary Shrink:** Sweep top row (top++), right col (right--), bottom row (bottom--), left col (left++).
2. **Output:** Print all 9 visited bin numbers in spiral order.

### Problem Requirement
Visit and print every cell of a 3-by-3 grid in clockwise inward spiral order.

### Sample Input
3x3 Grid: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]

### Sample Output
Spiral Order: [1, 2, 3, 6, 9, 8, 7, 4, 5]

## Problem Statement 17: Grid 90-Degree Clockwise Floor Plan Rotator

### Scenario
Architect Diya rotates a 3-by-3 floor-plan grid ([[1,2,3],[4,5,6],[7,8,9]]) exactly 90 degrees clockwise so the top entrance faces right instead.

Swap row and column positions, then reverse every row left-to-right to achieve the crisp 90-degree clockwise rotation in place.

### Problem Details
1. **Two-Step Rotation:** First flip across main diagonal, then reverse each row left to right.
2. **Print:** Display all 3 rotated rows.

### Problem Requirement
Rotate a 3-by-3 square grid 90 degrees clockwise in place and print the rotated rows.

### Sample Input
Original: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]

### Sample Output
Rotated 90 Clockwise:

[7, 4, 1]

[8, 5, 2]

[9, 6, 3]

## Problem Statement 18: Terrain Map Saddle-Point Lookout Spotter

### Scenario
Hiker Arjun searches a 3-by-3 elevation grid ([[3,7,8],[9,11,13],[15,16,17]]) for a special saddle lookout—a point that is strictly the lowest elevation in its own row AND simultaneously the highest elevation in its own column.

Check each row's minimum value and verify whether that exact cell is also the maximum in its column.

### Problem Details
1. **Dual Condition:** Cell must be minimum in its row and maximum in its column.
2. **Output:** Print the value and 1-based row/column position.

### Problem Requirement
Find the saddle point (row minimum and column maximum) inside a 3-by-3 elevation grid.

### Sample Input
Grid: [[3, 7, 8], [9, 11, 13], [15, 16, 17]]

### Sample Output
Saddle Point: 15 at (Row 3, Col 1)