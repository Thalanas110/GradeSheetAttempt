package utils;

/**
 * Utility class for grade calculations and validations
 */
public class GradeUtils {
    
    /**
     * Validate if a grade is within valid range
     */
    public static boolean isValidGrade(double grade) {
        return grade >= 0 && grade <= 100;
    }
    
    /**
     * Validate if a course code is valid (not empty and follows pattern)
     */
    public static boolean isValidCourseCode(String courseCode) {
        return courseCode != null && !courseCode.trim().isEmpty() && 
               courseCode.trim().length() >= 2;
    }
    
    /**
     * Validate if a course name is valid
     */
    public static boolean isValidCourseName(String courseName) {
        return courseName != null && !courseName.trim().isEmpty() && 
               courseName.trim().length() >= 3;
    }
    
    /**
     * Get grade point description
     */
    public static String getGradePointDescription(double gradePoints) {
        if (gradePoints == -1) {
            return "Incomplete";
        } else if (gradePoints >= 1.0 && gradePoints <= 1.25) {
            return "Excellent";
        } else if (gradePoints >= 1.5 && gradePoints <= 1.75) {
            return "Very Good";
        } else if (gradePoints >= 2.0 && gradePoints <= 2.25) {
            return "Good";
        } else if (gradePoints >= 2.5 && gradePoints <= 2.75) {
            return "Satisfactory";
        } else if (gradePoints == 3.0) {
            return "Passed";
        } else if (gradePoints == 5.0) {
            return "Failed";
        } else {
            return "Invalid";
        }
    }
    
    /**
     * Format grade for display
     */
    public static String formatGrade(double grade) {
        return String.format("%.2f%%", grade);
    }
    
    /**
     * Format GPA for display
     */
    public static String formatGPA(double gpa) {
        return String.format("%.2f", gpa);
    }
}
