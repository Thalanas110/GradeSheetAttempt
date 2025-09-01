# Tiring

Here's the basis

| Grade Points | Percentage | Remarks     |
|-------------|------------|-------------|
| 1.0         | 99-100     | PASSED      |
| 1.25        | 96-98      | PASSED      |
| 1.5         | 93-95      | PASSED      |
| 1.75        | 90-92      | PASSED      |
| 2.0         | 87-89      | PASSED      |
| 2.25        | 84-86      | PASSED      |
| 2.5         | 81-83      | PASSED      |
| 2.75        | 78-80      | PASSED      |
| 3.0         | 75-77      | PASSED      |
| 5.0         | 74 below   | FAILED      |
| INC         | Invalid    | INCOMPLETE  |

## INC (Incomplete) Grade Handling

The system has comprehensive support for **INC (Incomplete)** grades:

### How to Enter INC Grades
- Type **"INC"** (case-insensitive) in the grade field
- Invalid numeric entries (negative, >100) automatically become INC
- Non-numeric text entries automatically become INC

### INC Grade Behavior
- **Display**: Shows "INC" in both grade and grade points columns
- **GPA Calculation**: INC grades are **excluded** from GPA calculation
- **Overall Status**: Any INC grade makes overall status "INCOMPLETE"
- **Statistics**: INC courses are counted separately in course statistics
- **Visual Indication**: INC grades appear with warning color coding

### Examples of INC Assignment
```
✅ Valid Inputs:
- "INC" → INC grade
- "85" → 85% (2.25 grade points)
- "92.5" → 92.5% (1.75 grade points)

❌ Invalid Inputs (become INC):
- "-10" → INC
- "105" → INC  
- "ABC" → INC
- "" (empty) → INC
```

## Project Structure

```
src/
├── GradingSystemApp.java    
├── model/
│   ├── Course.java           
│   └── Student.java          
├── gui/
│   └── GradingSystemGUI.java 
└── utils/
    ├── GradeUtils.java       
    └── UIUtils.java          
```

### if else
if else moments

```java
if (grade >= 99 && grade <= 100) {
    this.gradePoints = 1.0;
} else if (grade >= 96 && grade <= 98) {
    this.gradePoints = 1.25;
} else if (grade >= 93 && grade <= 95) {
    this.gradePoints = 1.5;
}
// ... and so on
```

