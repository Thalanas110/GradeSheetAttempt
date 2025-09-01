# Tiring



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

## Project Structure

```
src/
├── GradingSystemApp.java     # Main application entry point
├── model/
│   ├── Course.java           # Course entity class
│   └── Student.java          # Student entity class
├── gui/
│   └── GradingSystemGUI.java # Main GUI window
└── utils/
    ├── GradeUtils.java       # Grade validation and formatting utilities
    └── UIUtils.java          # UI styling and component utilities
```

## How to Run

1. **Compile the application:**
   ```bash
   javac -d . src/*.java src/model/*.java src/gui/*.java src/utils/*.java
   ```

2. **Run the application:**
   ```bash
   java GradingSystemApp
   ```

## How to Use

### Adding a Course
1. Enter the course code (e.g., "CS101")
2. Enter the course name (e.g., "Introduction to Computer Science")
3. Enter the grade percentage (0-100)
4. Click "Add Course"

### Editing a Course
1. Click on a course in the table to select it
2. Modify the fields as needed
3. Click "Update Course"

### Deleting a Course
1. Enter the course code to delete
2. Click "Delete Course"
3. Confirm the deletion

### Features Overview
- **Real-time GPA Calculation**: Automatically calculates and displays GPA
- **Status Tracking**: Shows overall academic status (PASSED/FAILED/INCOMPLETE)
- **Course Statistics**: Displays count of passed, failed, and incomplete courses
- **Grade Point Conversion**: Automatic conversion using if-else-if structure
- **Input Validation**: Prevents invalid data entry
- **Beautiful Interface**: Modern, professional-looking GUI

## Technical Details

### Object-Oriented Design
- **Course Class**: Encapsulates course data and grade calculations
- **Student Class**: Manages collection of courses and student operations
- **Utility Classes**: Separate concerns for grade calculations and UI styling
- **GUI Class**: Handles user interface and user interactions

### Grade Calculation Logic
The application uses a comprehensive if-else-if structure to determine grade points:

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

### GUI Features
- **Custom Styling**: Professional color scheme and typography
- **Responsive Design**: Adapts to different window sizes
- **Interactive Elements**: Hover effects and visual feedback
- **Data Validation**: Real-time input validation with user-friendly messages
- **Color-Coded Status**: Visual indicators for course status

## Screenshots Description

The application features:
- **Header Section**: Displays student information, GPA, and overall status
- **Course Form**: Left panel for adding/editing course information
- **Courses Table**: Central table showing all enrolled courses with status colors
- **Grading Scale**: Reference table showing the complete grading system
- **Action Buttons**: Styled buttons for all CRUD operations

## Requirements

- Java 8 or higher
- Swing GUI toolkit (included with Java)

## Author

Created as a demonstration of Java Swing GUI development with OOP principles.

## License

This project is for educational purposes.
