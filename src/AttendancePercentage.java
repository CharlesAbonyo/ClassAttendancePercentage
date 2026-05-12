import javax.swing.JOptionPane;

public class AttendancePercentage {

    public static void main(String[] args) {
        
        // Input for Total Classes
        String totalInput = JOptionPane.showInputDialog("Enter Total Number of Classes:");
        if (totalInput == null) return; // Exit if user clicks cancel
        double totalClasses = Double.parseDouble(totalInput);
        
        // Input for Classes Attended
        String attendedInput = JOptionPane.showInputDialog("Enter Total Number of Classes Attended:");
        if (attendedInput == null) return;
        double classesAttended = Double.parseDouble(attendedInput);
        
        // Calculation
        double attendancePercentage = (classesAttended / totalClasses) * 100;
        
        // Determine Eligibility
        String status;
        if (attendancePercentage < 50) {
            status = "Not Eligible";
        } else if (attendancePercentage < 75) {
            status = "Eligible with Penalty";
        } else {
            status = "Fully Eligible";
        }
        
        // Final Output Display
        String resultMessage = String.format(
            "Attendance: %.2f%%\nStatus: %s\n\nThank You for Visiting and have a nice day!\n/@/@/ ch@py /@/@/", 
            attendancePercentage, status
        );
        
        JOptionPane.showMessageDialog(null, resultMessage);
    }
}