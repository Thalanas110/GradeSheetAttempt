package test;

import model.*;
import utils.*;

/**
 * Test class to demonstrate INC grade handling
 */
public class INCGradeTest {
    
    public static void main(String[] args) {
        System.out.println("=== INC Grade Handling Test ===");
        System.out.println();
        
        // Test valid grades
        System.out.println("Testing valid grade inputs:");
        testGrade("85");      // Should be 2.25
        testGrade("92");      // Should be 1.75
        testGrade("65");      // Should be 5.0 (FAILED)
        testGrade("INC");     // Should be INC (INCOMPLETE)
        testGrade("-5");      // Should be INC (INCOMPLETE)
        testGrade("105");     // Should be INC (INCOMPLETE)
        testGrade("ABC");     // Should be INC (INCOMPLETE)
        
        System.out.println();
        System.out.println("=== Student GPA Test with INC ===");
        
        Student student = new Student("2024-001", "Test Student");
        
        // Add courses with various grades including INC
        student.addCourse(new Course("CS101", "Computer Science", GradeUtils.parseGrade("85")));
        student.addCourse(new Course("MATH101", "Mathematics", GradeUtils.parseGrade("92")));
        student.addCourse(new Course("ENG101", "English", GradeUtils.parseGrade("INC")));
        student.addCourse(new Course("PHYS101", "Physics", GradeUtils.parseGrade("78")));
        
        System.out.println("Courses:");
        for (Course course : student.getCourses()) {
            System.out.println("- " + course.toString());
        }
        
        System.out.println();
        System.out.println("GPA: " + GradeUtils.formatGPA(student.calculateGPA()));
        System.out.println("Overall Status: " + student.getOverallStatus());
        System.out.println("Passed: " + student.getPassedCoursesCount());
        System.out.println("Failed: " + student.getFailedCoursesCount());
        System.out.println("Incomplete: " + student.getIncompleteCoursesCount());
    }
    
    private static void testGrade(String input) {
        boolean isValid = GradeUtils.isValidGradeString(input);
        double parsedGrade = GradeUtils.parseGrade(input);
        Course testCourse = new Course("TEST", "Test Course", parsedGrade);
        
        System.out.printf("Input: %-5s | Valid: %-5s | Parsed: %-6s | Grade Points: %-4s | Status: %s%n", 
            input, isValid, 
            parsedGrade == -1 ? "INC" : String.valueOf(parsedGrade),
            testCourse.getGradePointsDisplay(),
            testCourse.getRemarks());
    }
}
