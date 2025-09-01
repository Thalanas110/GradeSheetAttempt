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
     * Validate if a grade string is valid (number 0-100 or "INC")
     */
    public static boolean isValidGradeString(String gradeStr) {
        if (gradeStr == null || gradeStr.trim().isEmpty()) {
            return false;
        }
        
        String trimmed = gradeStr.trim().toUpperCase();
        
        // Check if it's "INC"
        if (trimmed.equals("INC")) {
            return true;
        }
        
        // Check if it's a valid number
        try {
            double grade = Double.parseDouble(trimmed);
            return grade >= 0 && grade <= 100;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    /**
     * Parse grade string to double value (-1 for INC)
     */
    public static double parseGrade(String gradeStr) {
        if (gradeStr == null || gradeStr.trim().isEmpty()) {
            return -1;
        }
        
        String trimmed = gradeStr.trim().toUpperCase();
        
        // Return -1 for INC to trigger incomplete status
        if (trimmed.equals("INC")) {
            return -1;
        }
        
        try {
            double grade = Double.parseDouble(trimmed);
            if (grade >= 0 && grade <= 100) {
                return grade;
            } else {
                return -1; // Invalid numeric range becomes INC
            }
        } catch (NumberFormatException e) {
            return -1; // Invalid format becomes INC
        }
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
        if (grade == -1) {
            return "INC";
        }
        return String.format("%.2f%%", grade);
    }
    
    /**
     * Format GPA for display
     */
    public static String formatGPA(double gpa) {
        return String.format("%.2f", gpa);
    }
}
