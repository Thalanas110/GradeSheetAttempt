import gui.GradingSystemGUI;
import javax.swing.SwingUtilities;

/**
 * Main class to launch the Advanced Grading System application
 */
public class GradingSystemApp {
    
    public static void main(String[] args) {
        // Launch the application on the Event Dispatch Thread
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    // Create and display the main window
                    GradingSystemGUI mainWindow = new GradingSystemGUI();
                    mainWindow.setVisible(true);
                    
                    System.out.println("=================================");
                    System.out.println("Advanced Grading System Started");
                    System.out.println("=================================");
                    System.out.println("Features:");
                    System.out.println("- Add, Edit, Delete Courses");
                    System.out.println("- Automatic Grade Point Calculation");
                    System.out.println("- Beautiful Swing GUI");
                    System.out.println("- Object-Oriented Design");
                    System.out.println("- Real-time GPA Calculation");
                    System.out.println("=================================");
                    
                } catch (Exception e) {
                    System.err.println("Error starting application: " + e.getMessage());
                    e.printStackTrace();
                }
            }
        });
    }
}
