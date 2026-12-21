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