package gui;

import model.*;
import utils.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Main GUI window for the Grading System
 */
public class GradingSystemGUI extends JFrame {
    private Student student;
    private DefaultTableModel tableModel;
    private JTable coursesTable;
    private JLabel gpaLabel;
    private JLabel statusLabel;
    private JLabel statsLabel;
    
    // Form components
    private JTextField courseCodeField;
    private JTextField courseNameField;
    private JTextField gradeField;
    
    public GradingSystemGUI() {
        student = new Student("2024-001", "Student Name");
        initializeGUI();
        updateDisplay();
    }
    
    private void initializeGUI() {
        setTitle("Advanced Grading System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(UIUtils.BACKGROUND_COLOR);
        
        // Create main components
        createHeader();
        createMainContent();
        createFooter();
        
        // Set window properties
        setSize(1200, 800);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(1000, 600));
    }
    
    private void createHeader() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(UIUtils.PRIMARY_COLOR);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        JLabel titleLabel = new JLabel("Advanced Grading System");
        titleLabel.setFont(UIUtils.TITLE_FONT);
        titleLabel.setForeground(Color.WHITE);
        
        JLabel subtitleLabel = new JLabel("Manage courses, grades, and academic performance");
        subtitleLabel.setFont(UIUtils.BODY_FONT);
        subtitleLabel.setForeground(Color.WHITE);
        
        JPanel titlePanel = new JPanel(new BorderLayout());
        titlePanel.setOpaque(false);
        titlePanel.add(titleLabel, BorderLayout.NORTH);
        titlePanel.add(subtitleLabel, BorderLayout.CENTER);
        
        headerPanel.add(titlePanel, BorderLayout.WEST);
        
        // Student info panel
        JPanel studentInfoPanel = createStudentInfoPanel();
        headerPanel.add(studentInfoPanel, BorderLayout.EAST);
        
        add(headerPanel, BorderLayout.NORTH);
    }
    
    private JPanel createStudentInfoPanel() {
        JPanel panel = new JPanel(new GridLayout(3, 1, 5, 5));
        panel.setOpaque(false);
        
        gpaLabel = new JLabel("GPA: 0.00");
        gpaLabel.setFont(UIUtils.SUBTITLE_FONT);
        gpaLabel.setForeground(Color.WHITE);
        
        statusLabel = new JLabel("Status: NO COURSES");
        statusLabel.setFont(UIUtils.BODY_FONT);
        statusLabel.setForeground(Color.WHITE);
        
        statsLabel = new JLabel("Courses: 0");
        statsLabel.setFont(UIUtils.BODY_FONT);
        statsLabel.setForeground(Color.WHITE);
        
        panel.add(gpaLabel);
        panel.add(statusLabel);
        panel.add(statsLabel);
        
        return panel;
    }
    
    private void createMainContent() {
        JPanel mainPanel = new JPanel(new BorderLayout(20, 20));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(UIUtils.BACKGROUND_COLOR);
        
        // Left panel - Course form
        JPanel leftPanel = createCourseFormPanel();
        
        // Right panel - Courses table and grading scale
        JPanel rightPanel = createTableAndScalePanel();
        
        mainPanel.add(leftPanel, BorderLayout.WEST);
        mainPanel.add(rightPanel, BorderLayout.CENTER);
        
        add(mainPanel, BorderLayout.CENTER);
    }
    
    private JPanel createCourseFormPanel() {
        JPanel formPanel = UIUtils.createStyledPanel();
        formPanel.setLayout(new BorderLayout());
        formPanel.setPreferredSize(new Dimension(350, 0));
        
        // Title
        JLabel formTitle = UIUtils.createStyledLabel("Course Management", UIUtils.SUBTITLE_FONT);
        formTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        // Form fields
        JPanel fieldsPanel = new JPanel(new GridBagLayout());
        fieldsPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 0, 5, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Course Code
        gbc.gridx = 0; gbc.gridy = 0;
        fieldsPanel.add(UIUtils.createStyledLabel("Course Code:", UIUtils.BODY_FONT), gbc);
        gbc.gridy = 1;
        courseCodeField = UIUtils.createStyledTextField();
        courseCodeField.setPreferredSize(new Dimension(0, 35));
        fieldsPanel.add(courseCodeField, gbc);
        
        // Course Name
        gbc.gridy = 2;
        fieldsPanel.add(UIUtils.createStyledLabel("Course Name:", UIUtils.BODY_FONT), gbc);
        gbc.gridy = 3;
        courseNameField = UIUtils.createStyledTextField();
        courseNameField.setPreferredSize(new Dimension(0, 35));
        fieldsPanel.add(courseNameField, gbc);
        
        // Grade
        gbc.gridy = 4;
        fieldsPanel.add(UIUtils.createStyledLabel("Grade (%):", UIUtils.BODY_FONT), gbc);
        gbc.gridy = 5;
        gradeField = UIUtils.createStyledTextField();
        gradeField.setPreferredSize(new Dimension(0, 35));
        fieldsPanel.add(gradeField, gbc);
        
        // Buttons
        JPanel buttonPanel = createButtonPanel();
        gbc.gridy = 6;
        gbc.insets = new Insets(20, 0, 0, 0);
        fieldsPanel.add(buttonPanel, gbc);
        
        formPanel.add(formTitle, BorderLayout.NORTH);
        formPanel.add(fieldsPanel, BorderLayout.CENTER);
        
        return formPanel;
    }
    
    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        buttonPanel.setOpaque(false);
        
        JButton addButton = UIUtils.createStyledButton("Add Course", UIUtils.SUCCESS_COLOR);
        JButton updateButton = UIUtils.createStyledButton("Update Course", UIUtils.WARNING_COLOR);
        JButton deleteButton = UIUtils.createStyledButton("Delete Course", UIUtils.DANGER_COLOR);
        JButton clearButton = UIUtils.createStyledButton("Clear Fields", UIUtils.LIGHT_GRAY);
        
        // Add action listeners
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addCourse();
            }
        });
        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateCourse();
            }
        });
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteCourse();
            }
        });
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearFields();
            }
        });
        
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        
        return buttonPanel;
    }
    
    private JPanel createTableAndScalePanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 20));
        panel.setOpaque(false);
        
        // Courses table
        JPanel tablePanel = createCoursesTablePanel();
        
        // Grading scale
        JPanel scalePanel = createGradingScalePanel();
        
        panel.add(tablePanel, BorderLayout.CENTER);
        panel.add(scalePanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    private JPanel createCoursesTablePanel() {
        JPanel panel = UIUtils.createStyledPanel();
        panel.setLayout(new BorderLayout());
        
        JLabel tableTitle = UIUtils.createStyledLabel("Enrolled Courses", UIUtils.SUBTITLE_FONT);
        tableTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        
        // Create table
        String[] columnNames = {"Course Code", "Course Name", "Grade (%)", "Grade Points", "Remarks"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        coursesTable = new JTable(tableModel);
        coursesTable.setFont(UIUtils.BODY_FONT);
        coursesTable.setRowHeight(30);
        coursesTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        coursesTable.getTableHeader().setFont(UIUtils.BUTTON_FONT);
        coursesTable.getTableHeader().setBackground(UIUtils.SECONDARY_COLOR);
        coursesTable.getTableHeader().setForeground(Color.WHITE);
        
        // Custom cell renderer for status colors
        coursesTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component component = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                if (!isSelected && column == 4) { // Remarks column
                    String remarks = (String) value;
                    setBackground(UIUtils.getStatusColor(remarks));
                    setForeground(Color.WHITE);
                    setFont(getFont().deriveFont(Font.BOLD));
                } else if (!isSelected) {
                    setBackground(Color.WHITE);
                    setForeground(UIUtils.TEXT_COLOR);
                    setFont(UIUtils.BODY_FONT);
                }
                
                return component;
            }
        });
        
        // Add selection listener
        coursesTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedCourse();
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(coursesTable);
        scrollPane.setPreferredSize(new Dimension(0, 300));
        
        panel.add(tableTitle, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createGradingScalePanel() {
        JPanel panel = UIUtils.createStyledPanel();
        panel.setLayout(new BorderLayout());
        panel.setPreferredSize(new Dimension(0, 200));
        
        JLabel scaleTitle = UIUtils.createStyledLabel("Grading Scale", UIUtils.SUBTITLE_FONT);
        scaleTitle.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        
        // Create grading scale table
        String[] scaleColumns = {"Grade Points", "Percentage", "Remarks"};
        Object[][] scaleData = {
            {"1.0", "99-100", "PASSED"},
            {"1.25", "96-98", "PASSED"},
            {"1.5", "93-95", "PASSED"},
            {"1.75", "90-92", "PASSED"},
            {"2.0", "87-89", "PASSED"},
            {"2.25", "84-86", "PASSED"},
            {"2.5", "81-83", "PASSED"},
            {"2.75", "78-80", "PASSED"},
            {"3.0", "75-77", "PASSED"},
            {"5.0", "74 below", "FAILED"},
            {"INC", "Invalid", "INCOMPLETE"}
        };
        
        JTable scaleTable = new JTable(scaleData, scaleColumns);
        scaleTable.setFont(UIUtils.BODY_FONT);
        scaleTable.setRowHeight(25);
        scaleTable.setEnabled(false);
        scaleTable.getTableHeader().setFont(UIUtils.BUTTON_FONT);
        scaleTable.getTableHeader().setBackground(UIUtils.PRIMARY_COLOR);
        scaleTable.getTableHeader().setForeground(Color.WHITE);
        
        JScrollPane scaleScrollPane = new JScrollPane(scaleTable);
        
        panel.add(scaleTitle, BorderLayout.NORTH);
        panel.add(scaleScrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    
    private void createFooter() {
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        footerPanel.setBackground(UIUtils.LIGHT_GRAY);
        footerPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        
        JLabel footerLabel = new JLabel("Advanced Grading System © 2025 - Java Swing Application");
        footerLabel.setFont(UIUtils.BODY_FONT);
        footerLabel.setForeground(Color.WHITE);
        
        footerPanel.add(footerLabel);
        add(footerPanel, BorderLayout.SOUTH);
    }
    
    // Event handlers
    private void addCourse() {
        try {
            String courseCode = courseCodeField.getText().trim().toUpperCase();
            String courseName = courseNameField.getText().trim();
            String gradeText = gradeField.getText().trim();
            
            if (!GradeUtils.isValidCourseCode(courseCode)) {
                UIUtils.showStyledMessage(this, "Please enter a valid course code (at least 2 characters).", 
                    "Invalid Input", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            if (!GradeUtils.isValidCourseName(courseName)) {
                UIUtils.showStyledMessage(this, "Please enter a valid course name (at least 3 characters).", 
                    "Invalid Input", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            double grade = Double.parseDouble(gradeText);
            if (!GradeUtils.isValidGrade(grade)) {
                UIUtils.showStyledMessage(this, "Please enter a valid grade (0-100).", 
                    "Invalid Input", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            if (student.findCourse(courseCode) != null) {
                UIUtils.showStyledMessage(this, "A course with this code already exists.", 
                    "Duplicate Course", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            Course course = new Course(courseCode, courseName, grade);
            student.addCourse(course);
            updateDisplay();
            clearFields();
            
            UIUtils.showStyledMessage(this, "Course added successfully!", 
                "Success", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (NumberFormatException e) {
            UIUtils.showStyledMessage(this, "Please enter a valid numeric grade.", 
                "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void updateCourse() {
        try {
            String courseCode = courseCodeField.getText().trim().toUpperCase();
            String courseName = courseNameField.getText().trim();
            String gradeText = gradeField.getText().trim();
            
            if (!GradeUtils.isValidCourseCode(courseCode)) {
                UIUtils.showStyledMessage(this, "Please enter a valid course code.", 
                    "Invalid Input", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            if (!GradeUtils.isValidCourseName(courseName)) {
                UIUtils.showStyledMessage(this, "Please enter a valid course name.", 
                    "Invalid Input", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            double grade = Double.parseDouble(gradeText);
            if (!GradeUtils.isValidGrade(grade)) {
                UIUtils.showStyledMessage(this, "Please enter a valid grade (0-100).", 
                    "Invalid Input", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            if (student.updateCourse(courseCode, courseName, grade)) {
                updateDisplay();
                clearFields();
                UIUtils.showStyledMessage(this, "Course updated successfully!", 
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                UIUtils.showStyledMessage(this, "Course not found. Please check the course code.", 
                    "Course Not Found", JOptionPane.WARNING_MESSAGE);
            }
            
        } catch (NumberFormatException e) {
            UIUtils.showStyledMessage(this, "Please enter a valid numeric grade.", 
                "Invalid Input", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void deleteCourse() {
        String courseCode = courseCodeField.getText().trim().toUpperCase();
        
        if (!GradeUtils.isValidCourseCode(courseCode)) {
            UIUtils.showStyledMessage(this, "Please enter a valid course code.", 
                "Invalid Input", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int result = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete the course: " + courseCode + "?", 
            "Confirm Delete", JOptionPane.YES_NO_OPTION);
        
        if (result == JOptionPane.YES_OPTION) {
            if (student.removeCourse(courseCode)) {
                updateDisplay();
                clearFields();
                UIUtils.showStyledMessage(this, "Course deleted successfully!", 
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                UIUtils.showStyledMessage(this, "Course not found. Please check the course code.", 
                    "Course Not Found", JOptionPane.WARNING_MESSAGE);
            }
        }
    }
    
    private void clearFields() {
        courseCodeField.setText("");
        courseNameField.setText("");
        gradeField.setText("");
    }
    
    private void loadSelectedCourse() {
        int selectedRow = coursesTable.getSelectedRow();
        if (selectedRow >= 0) {
            courseCodeField.setText((String) tableModel.getValueAt(selectedRow, 0));
            courseNameField.setText((String) tableModel.getValueAt(selectedRow, 1));
            String gradeStr = (String) tableModel.getValueAt(selectedRow, 2);
            gradeField.setText(gradeStr.replace("%", ""));
        }
    }
    
    private void updateDisplay() {
        // Update table
        tableModel.setRowCount(0);
        for (Course course : student.getCourses()) {
            Object[] row = {
                course.getCourseCode(),
                course.getCourseName(),
                GradeUtils.formatGrade(course.getGrade()),
                course.getGradePointsDisplay(),
                course.getRemarks()
            };
            tableModel.addRow(row);
        }
        
        // Update header information
        double gpa = student.calculateGPA();
        gpaLabel.setText("GPA: " + GradeUtils.formatGPA(gpa));
        statusLabel.setText("Status: " + student.getOverallStatus());
        
        int totalCourses = student.getTotalCourses();
        int passedCourses = student.getPassedCoursesCount();
        int failedCourses = student.getFailedCoursesCount();
        int incompleteCourses = student.getIncompleteCoursesCount();
        
        statsLabel.setText(String.format("Courses: %d (P:%d, F:%d, I:%d)", 
            totalCourses, passedCourses, failedCourses, incompleteCourses));
    }
}
