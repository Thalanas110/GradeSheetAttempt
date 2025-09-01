package model;

import java.util.*;

/**
 * Student class to manage a collection of courses
 */
public class Student {
    private String studentId;
    private String studentName;
    private List<Course> courses;
    
    public Student(String studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.courses = new ArrayList<>();
    }
    
    public Student() {
        this("", "");
    }
    
    // Course management methods
    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
        }
    }
    
    public boolean removeCourse(String courseCode) {
        return courses.removeIf(course -> course.getCourseCode().equals(courseCode));
    }
    
    public Course findCourse(String courseCode) {
        return courses.stream()
                .filter(course -> course.getCourseCode().equals(courseCode))
                .findFirst()
                .orElse(null);
    }
    
    public boolean updateCourse(String courseCode, String newCourseName, double newGrade) {
        Course course = findCourse(courseCode);
        if (course != null) {
            course.setCourseName(newCourseName);
            course.setGrade(newGrade);
            return true;
        }
        return false;
    }
    
    /**
     * Calculate overall GPA using weighted average
     */
    public double calculateGPA() {
        if (courses.isEmpty()) {
            return 0.0;
        }
        
        double totalPoints = 0.0;
        int validCourses = 0;
        
        for (Course course : courses) {
            if (course.getGradePoints() != -1) { // Exclude INC grades
                totalPoints += course.getGradePoints();
                validCourses++;
            }
        }
        
        return validCourses > 0 ? totalPoints / validCourses : 0.0;
    }
    
    /**
     * Determine overall status using if-else-if structure
     */
    public String getOverallStatus() {
        if (courses.isEmpty()) {
            return "NO COURSES";
        }
        
        double gpa = calculateGPA();
        boolean hasIncomplete = courses.stream()
                .anyMatch(course -> course.getGradePoints() == -1);
        boolean hasFailed = courses.stream()
                .anyMatch(course -> course.getGradePoints() == 5.0);
        
        if (hasIncomplete) {
            return "INCOMPLETE";
        } 
        else if (hasFailed) {
            return "FAILED";
        } 
        else if (gpa >= 1.0 && gpa <= 3.0) {
            return "PASSED";
        } 
        else {
            return "FAILED";
        }
    }
    
    public int getPassedCoursesCount() {
        return (int) courses.stream()
                .filter(course -> course.getRemarks().equals("PASSED"))
                .count();
    }
    
    public int getFailedCoursesCount() {
        return (int) courses.stream()
                .filter(course -> course.getRemarks().equals("FAILED"))
                .count();
    }
    
    public int getIncompleteCoursesCount() {
        return (int) courses.stream()
                .filter(course -> course.getRemarks().equals("INCOMPLETE"))
                .count();
    }
    
    // Getters and Setters
    public String getStudentId() {
        return studentId;
    }
    
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
    
    public String getStudentName() {
        return studentName;
    }
    
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
    
    public List<Course> getCourses() {
        return new ArrayList<>(courses);
    }
    
    public int getTotalCourses() {
        return courses.size();
    }
}
