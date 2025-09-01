import gui.GradingSystemGUI;
import javax.swing.SwingUtilities;


public class GradingSystemApp 
{
    
    public static void main(String[] args) 
    {
        // app launch
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    // Create and display the main window
                    GradingSystemGUI mainWindow = new GradingSystemGUI();
                    mainWindow.setVisible(true);
                } 
                catch (Exception e) {
                    System.err.println("Error starting application: " + e.getMessage());
                    e.printStackTrace();
                }
            }
        });
    }
}
