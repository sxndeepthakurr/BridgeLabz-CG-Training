Day1 
Today i solved three questions of given by sahil kumar sir at first day training session dec 18 2026-Thank You

# Day 2 – Java Programming Practice

**Training:** Capgemini  
**Day:** 2  
**Language:** Java

## Problems Practised Today

### 7. Hotel Room Tariff Calculator

**Objective:** Calculate the total hotel bill based on room type, number of nights, peak season, weekend stay, and breakfast.

**Room Rates:**
- Standard (S): ₹2,500
- Deluxe (D): ₹4,000
- Suite (U): ₹7,000

**Additional Charges:**
- Peak season: 25% extra
- Weekend: ₹500 per night
- Breakfast: ₹350 per night

**Concepts Used:**
- Switch statement
- If-else conditions
- Percentage calculations
- Arithmetic operators
- Multiplication and addition

**Key Learning:**
Calculate the room price, apply additional charges per night, and multiply the final nightly amount by the number of nights.

---

### 8. Warehouse Four-Corner Overlap Rectangle Checker

**Objective:** Check whether two rectangular floor zones overlap and calculate their overlapping area.

**Important Formulas:**

```java
width = Math.min(x2, x4) - Math.max(x1, x3);

height = Math.min(y2, y4) - Math.max(y1, y3);

area = width * height;
```

**Overlap Condition:**

```java
width > 0 && height > 0
```

**Concepts Used:**
- `Math.min()`
- `Math.max()`
- Logical AND (`&&`)
- Coordinate geometry
- Conditional statements

**Key Learning:**
Two rectangles overlap only when both their overlapping width and height are positive. If they only touch at an edge or corner, the overlapping area is zero.

---

## Day 2 – Learning Summary

Today I practised two real-world Java programming problems:

1. Hotel room tariff calculation.
2. Rectangle overlap detection and area calculation.

**Main Takeaway:** Improved my understanding of conditional statements, switch cases, mathematical calculations, logical operators, and coordinate-based problem solving

# Day 3 – Java Programming Practice

**Day:** 3  
**Language:** Java  
**Problems Covered:** 9, 10, 11, 12

---

## 9. Smart Thermostat Seasonal Energy Mode Selector

**Objective:** Select the air-conditioning mode based on the season (Summer/Winter) and room temperature.

**Conditions:**

| Season | Temperature | Mode |
|---|---|---|
| Summer | Above 28°C | High Cool |
| Summer | 23–28°C | Eco Cool |
| Summer | Below 23°C | Fan Only |
| Winter | Below 16°C | High Heat |
| Winter | 16–22°C | Eco Heat |
| Winter | Above 22°C | Fan Only |

**Sample Input:**
- Season: S (Summer)
- Temperature: 26°C

**Expected Output:**
```text
Season: Summer | Temp: 26 C -> Mode: Eco Cool
```

**Concepts Used:**
- Nested if-else statements
- Character and String data types
- Relational operators
- Conditional statements

**Key Learning:**
Use the season as the outer condition and temperature as the inner condition to select the correct operating mode.

---

## 10. Combined Access Rights Checker (View, Edit, Delete)

**Objective:** Decode numeric permission flags and independently check View, Edit, and Delete permissions.

**Permission Flags:**

| Permission | Flag | Binary |
|---|---:|---|
| View | 1 | 001 |
| Edit | 2 | 010 |
| Delete | 4 | 100 |

**Sample Input:**
```text
Permission Code: 5
```

**Expected Output:**
```text
Code 5 -> View: Yes | Edit: No | Delete: Yes
```

**Important Logic:**
```java
(code & permissionFlag) != 0
```

**Concepts Used:**
- Bitwise AND (`&`)
- Bitmasking
- Ternary operator (`?:`)
- Binary number representation

**Key Learning:**
Multiple permissions can be stored in a single integer. Bitwise AND checks whether an individual permission is enabled.

---

## 11. University Ending Score & Honors Standing Converter

**Objective:** Calculate the percentage, convert it into a 10-point score, and determine academic standing using subject marks.

**Sample Input:**
```text
Marks: 92, 88, 90
```

**Important Formulas:**

```java
percentage = (m1 + m2 + m3) / 3.0;

score = percentage / 10.0;
```

**Academic Standing Conditions:**

| Condition | Standing |
|---|---|
| Any subject below 40 | Fail |
| Score >= 8.5 and every subject >= 50 | First Division with Distinction |
| Score >= 6.0 | First Division |
| Score >= 4.0 | Pass |
| Otherwise | Fail |

**Expected Output:**
```text
Percentage: 90.00% | Score: 9.00/10 | Standing: First Division with Distinction
```

**Concepts Used:**
- If-else-if ladder
- Logical AND (`&&`)
- Logical OR (`||`)
- Floating-point division
- `printf()` formatting
- Multiple-condition checking

**Key Learning:**
Check the subject failure condition first. Distinction requires both the minimum score and the minimum mark in every subject.

---

## 12. Water Supply Meter Tiered Commercial Bill

**Objective:** Calculate a commercial water bill using progressive consumption slabs, conservation rebate, and high-usage levy.

**Water Tariff:**

| Consumption | Rate |
|---|---:|
| First 20 kL | ₹15/kL |
| Next 30 kL | ₹28/kL |
| Above 50 kL | ₹42/kL |

**Additional Rules:**
- Usage below 15 kL: ₹100 rebate.
- Usage above 60 kL: 12% levy on usage charge.

**Sample Input:**
```text
Usage: 65 kL
```

**Calculation:**

| Slab | Calculation | Amount |
|---|---|---:|
| First 20 kL | 20 × 15 | ₹300 |
| Next 30 kL | 30 × 28 | ₹840 |
| Remaining 15 kL | 15 × 42 | ₹630 |
| Usage Charge | | ₹1,770 |
| 12% Levy | 1770 × 0.12 | ₹212.40 |
| Final Total | 1770 + 212.40 | ₹1,982.40 |

**Expected Output:**
```text
Usage Charge: Rs 1770.00 | Levy (12%): Rs 212.40 | Total: Rs 1982.40
```

**Concepts Used:**
- If-else-if ladder
- Progressive slab calculation
- Arithmetic operators
- Percentage calculations
- Double data type
- Scanner class
- `printf()` formatting

**Key Learning:**
In progressive billing, each consumption portion is charged at its respective slab rate rather than applying the highest rate to the entire consumption.

---

## Day 3 – Important Java Concepts Revised

| Java Concept | Used In |
|---|---|
| Nested if-else | Q9 |
| Switch / conditional logic | Q9 |
| Bitwise AND (`&`) | Q10 |
| Bitmasking | Q10 |
| Ternary operator | Q10 |
| Logical AND (`&&`) | Q11 |
| Logical OR (`||`) | Q11 |
| Floating-point division | Q11 |
| Progressive slab calculation | Q12 |
| Scanner class | Q12 |
| `printf()` formatting | Q11, Q12 |

## Day 3 – Learning Summary

Today I practised four real-world Java programming problems:

1. Smart Thermostat Seasonal Energy Mode Selector.
2. Combined Access Rights Checker using Bitmasking.
3. University Ending Score and Honors Standing Converter.
4. Water Supply Meter Tiered Commercial Bill.

**Main Takeaways:**
- Applying nested conditions to real-world scenarios.
- Understanding bitwise operators and permission flags.
- Calculating percentages and academic grades.
- Implementing progressive billing systems.
- Handling multiple conditions and mathematical calculations in Java.

**Revision Goal:** Re-solve all four problems independently, understand the logic behind each condition, and practise explaining the approach during technical interviews.

# Day 4 – Java Programming Practice

  
**Day:** 4  
**Language:** Java  
**Problems Covered:** 13, 14, 15

---

## 13. Exact Change Coin & Note Minimum Breakdown

**Objective:** Calculate the change owed to a customer and distribute it using the minimum number of available Indian currency denominations.

**Available Denominations:**

₹500, ₹200, ₹100, ₹50, ₹20, ₹10, ₹5, ₹2, ₹1.

**Sample Input:**
```text
Paid: Rs 2000
Ticket Fare: Rs 637
```

**Calculation:**
- Change = 2000 - 637 = ₹1363.
- Use the largest denomination first, followed by smaller denominations.

**Expected Output:**
```text
Change Owed: Rs 1363
500x2 | 200x1 | 100x1 | 50x1 | 10x1 | 2x1 | 1x1
```

**Concepts Used:**
- Arrays
- Enhanced for loop
- Greedy algorithm
- Integer division (`/`)
- Modulus operator (`%`)
- Scanner class

**Key Learning:**

Use the greedy approach to select the largest possible denomination first. Division determines the number of notes, while modulus calculates the remaining amount.

---

## 14. Train Arrival 24-Hour Time Addition With Day Wrap

**Objective:** Calculate the arrival time by adding travel duration to the departure time and determine the number of days crossed.

**Sample Input:**
```text
Departure: 22:45
Travel Duration: 195 minutes
```

**Important Formulas:**

```java
totalMinutes = hour * 60 + minute + duration;

daysAhead = totalMinutes / 1440;

remaining = totalMinutes % 1440;

arrivalHour = remaining / 60;

arrivalMinute = remaining % 60;
```

**Expected Output:**
```text
Arrival Time: 02:00 (+1 day)
```

**Concepts Used:**
- Scanner class
- Time conversion
- Arithmetic operators
- Integer division
- Modulus operator
- `printf("%02d")`
- Input validation

**Key Learning:**

Convert the departure time into total minutes, add the travel duration, and use division and modulus to calculate the day offset and arrival time.

---

## 15. Parcel Delivery Priority Lane Score Assigner

**Objective:** Calculate a parcel priority score based on delivery conditions and assign an urgency tier.

**Priority Points:**

| Condition | Points |
|---|---:|
| Fragile | +40 |
| Perishable | +50 |
| Express | +30 |
| Distance above 200 km | +20 |

**Priority Tiers:**

| Score | Tier |
|---|---|
| 80 or above | Tier-1 Urgent |
| 40–79 | Tier-2 Fast |
| Below 40 | Tier-3 Standard |

**Sample Input:**
```text
Fragile: Yes
Perishable: No
Express: Yes
Distance: 250 km
```

**Calculation:**

40 + 0 + 30 + 20 = 90

**Expected Output:**
```text
Priority Score: 90 | Tier: Tier-1 Urgent
```

**Concepts Used:**
- Boolean variables
- Independent if statements
- If-else-if ladder
- `+=` compound assignment operator
- `equalsIgnoreCase()`
- Scanner class

**Key Learning:**

Use separate if statements because multiple conditions can be true simultaneously. Add all applicable points before determining the final priority tier.

---

## Day 4 – Important Java Concepts Revised

| Java Concept | Application |
|---|---|
| Arrays | Storing currency denominations |
| Enhanced for loop | Iterating through denominations |
| Greedy Algorithm | Minimum currency breakdown |
| Integer division (`/`) | Calculating counts |
| Modulus (`%`) | Finding remainders |
| Time conversion | Train arrival calculation |
| Boolean | Yes/No parcel conditions |
| `+=` | Updating priority score |
| If-else-if | Assigning priority tiers |
| Scanner | Taking runtime input |
| `printf()` | Formatting time and decimal output |

## Day 4 – Learning Summary

Today I practised three real-world Java programming problems:

1. Exact Change Coin and Note Minimum Breakdown.
2. Train Arrival 24-Hour Time Addition with Day Wrap.
3. Parcel Delivery Priority Lane Score Assigner.

**Main Takeaways:**
- Applied the greedy algorithm to currency distribution.
- Used division and modulus for mathematical problem-solving.
- Learned time conversion and 24-hour clock rollover.
- Practised Boolean conditions and priority-based scoring.
- Improved understanding of arrays, loops, and conditional statements.

**Revision Goal:** Re-solve all three problems without referring to the original solutions and explain the logic behind each algorithm.