# Daily Allowance Calculator - Java Interface Program

## Description
This program calculates daily allowance until April 30, 2026 and tracks semester allowance over 6 semesters with 3% increase every 2 semesters.

## Requirements
- Java Development Kit (JDK)
- NetBeans IDE (optional)

## Files
| File | Description |
|------|-------------|
| `DailyAllowanceDemo.java` | Version 1: Single Interface |
| `MultipleInterfaceDemo.java` | Version 2: Multiple Interfaces |

## How to Run

### Using Command Prompt/PowerShell
```cmd
javac DailyAllowanceDemo.java
java DailyAllowanceDemo

javac MultipleInterfaceDemo.java
java MultipleInterfaceDemo
```

### Using NetBeans
1. Create a new Java project
2. Copy and paste the code into new Java files
3. Right-click → Run File (or press Shift+F6)

---

## Program Results

### Version 1: Daily Allowance (Single Interface)
```
=========================================
  DAILY ALLOWANCE CALCULATOR
  (Single Interface Version)
=========================================
Start Date: 2026-02-18
End Date: 2026-04-30
Daily Rate: PHP 200.0
Days Remaining: 72
-----------------------------------
TOTAL ALLOWANCE: PHP 14400.0
=========================================
```

### Version 2: Multiple Interfaces
```
=========================================
  MULTIPLE INTERFACE IMPLEMENTATION
  (Daily Allowance + Semester Tracker)
=========================================

  DAILY ALLOWANCE (Interface 1)
-----------------------------------
Start Date: 2026-02-18
End Date: 2026-04-30
Daily Rate: PHP 200.0
Days Remaining: 72
TOTAL: PHP 14400.0

  SEMESTER TRACKER (Interface 2)
-----------------------------------
Weeks per Semester: 18
Base Weekly Rate: PHP 1500.0
Total Semesters: 6
Increase: 3% every 2 semesters

  SEMESTER ALLOWANCE BREAKDOWN
-----------------------------------
  Semester 1: PHP 1500.00/week x 18 weeks = PHP 27000.00  (+0%)
  Semester 2: PHP 1500.00/week x 18 weeks = PHP 27000.00  (+0%)
  Semester 3: PHP 1545.00/week x 18 weeks = PHP 27810.00  (+3%)
  Semester 4: PHP 1545.00/week x 18 weeks = PHP 27810.00  (+3%)
  Semester 5: PHP 1591.35/week x 18 weeks = PHP 28644.30  (+6%)
  Semester 6: PHP 1591.35/week x 18 weeks = PHP 28644.30  (+6%)
-----------------------------------
TOTAL 6-SEMESTER ALLOWANCE: PHP 166908.60
=========================================
```

---

## Summary
| Program | Result |
|---------|--------|
| Daily Allowance (Feb 18 - Apr 30, 2026) | PHP 14,400.00 |
| 6-Semester Total | PHP 166,908.60 |
