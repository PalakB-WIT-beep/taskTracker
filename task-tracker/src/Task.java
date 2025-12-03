import java.io.Serializable;

public class Task implements Serializable {
    private static final long serialVersionUID = 1L;

    private String taskName;
    private String description;
    private String assignedUser;
    private String assignedBy;
    private String status;

    // Constructor
    public Task(String taskName, String description, String assignedUser, String assignedBy) {
        this.taskName = taskName;
        this.description = description;
        this.assignedUser = assignedUser;
        this.assignedBy = assignedBy;
        this.status = "Pending"; // default status
    }

    // Getters
    public String getTaskName() {
        return taskName;
    }

    public String getDescription() {
        return description;
    }

    public String getAssignedUser() {
        return assignedUser;
    }

    public String getAssignedBy() {
        return assignedBy;
    }

    public String getStatus() {
        return status;
    }

    // Setter for status
    public void updateStatus(String status) {
        this.status = status;
    }

    // Print full task info (for admin)
    public void printTask() {
        System.out.println("Task: " + taskName);
        System.out.println("Description: " + description);
        System.out.println("Assigned to: " + assignedUser);
        System.out.println("Assigned by: " + assignedBy);
        System.out.println("Status: " + status);
    }

    // Print limited task info (for user)
    public void printTaskForUser() {
        System.out.println("Task: " + taskName);
        System.out.println("Description: " + description);
    }
}
