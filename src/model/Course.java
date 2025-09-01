package model;

/**
 * Course class representing a course with code, name, and grade
 */
public class Course {
    private String courseCode;
    private String courseName;
    private double grade;
    private double gradePoints;
    private String remarks;
    
    public Course(String courseCode, String courseName, double grade) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.grade = grade;
        calculateGradePoints();
        determineRemarks();
    }
    
    // Default constructor
    public Course() {
        this("", "", 0.0);
    }
    
    /**
     * Calculate grade points based on percentage using if-else-if structure
     */
    private void calculateGradePoints() {
        if (grade >= 99 && grade <= 100) {
            this.gradePoints = 1.0;
        } 
        else if (grade >= 96 && grade <= 98) {
            this.gradePoints = 1.25;
        } 
        else if (grade >= 93 && grade <= 95) {
            this.gradePoints = 1.5;
        } 
        else if (grade >= 90 && grade <= 92) {
            this.gradePoints = 1.75;
        } 
        else if (grade >= 87 && grade <= 89) {
            this.gradePoints = 2.0;
        } 
        else if (grade >= 84 && grade <= 86) {
            this.gradePoints = 2.25;
        } 
        else if (grade >= 81 && grade <= 83) {
            this.gradePoints = 2.5;
        } 
        else if (grade >= 78 && grade <= 80) {
            this.gradePoints = 2.75;
        } 
        else if (grade >= 75 && grade <= 77) {
            this.gradePoints = 3.0;
        } 
        else if (grade < 75 && grade >= 0) {
            this.gradePoints = 5.0;
        } 
        else {
            this.gradePoints = -1; // INC for invalid grades
        }
    }
    
    /**
     * Determine remarks based on grade points using if-else-if structure
     */
    private void determineRemarks() {
        if (gradePoints == -1) {
            this.remarks = "INCOMPLETE";
        } 
        else if (gradePoints >= 1.0 && gradePoints <= 3.0) {
            this.remarks = "PASSED";
        } 
        else if (gradePoints == 5.0) {
            this.remarks = "FAILED";
        } 
        else {
            this.remarks = "INCOMPLETE";
        }
    }
    
    // Getters and Setters
    public String getCourseCode() {
        return courseCode;
    }
    
    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }
    
    public String getCourseName() {
        return courseName;
    }
    
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
    
    public double getGrade() {
        return grade;
    }
    
    public void setGrade(double grade) {
        this.grade = grade;
        calculateGradePoints();
        determineRemarks();
    }
    
    public double getGradePoints() {
        return gradePoints;
    }
    
    public String getRemarks() {
        return remarks;
    }
    
    public String getGradePointsDisplay() {
        if (gradePoints == -1) {
            return "INC";
        }
        return String.valueOf(gradePoints);
    }
    
    @Override
    public String toString() {
        return String.format("%s - %s (%s - %s - %s)", 
                courseCode, courseName, utils.GradeUtils.formatGrade(grade), getGradePointsDisplay(), remarks);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Course course = (Course) obj;
        return courseCode.equals(course.courseCode);
    }
    
    @Override
    public int hashCode() {
        return courseCode.hashCode();
    }
}
