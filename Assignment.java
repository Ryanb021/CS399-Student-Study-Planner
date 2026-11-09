public class Assignment {

    // Variables to store assignment information
    private String assignmentName;
    private String courseCode;
    private String dueDate;
    private boolean completed;

    // Constructor to create a new Assignment
    public Assignment(String name, String code, String date) {
        assignmentName = name;
        courseCode = code;
        dueDate = date;
        completed = false;
    }

    // Get assignment name
    public String getAssignmentName() {
        return assignmentName;
    }

    // Get course code
    public String getCourseCode() {
        return courseCode;
    }

    // Get the due date
    public String getDueDate() {
        return dueDate;
    }

    // Check if assignment is completed
    public boolean isCompleted() {
        return completed;
    }

    // Mark the assignment as completed
    public void markCompleted() {
        completed = true;
    }

    // Display assignment information
    public void displayAssignment() {

        System.out.println("Assignment: " + assignmentName);
        System.out.println("Course: " + courseCode);
        System.out.println("Due date: " + dueDate);

        if (completed) {
            System.out.println("Status: Completed");
        } else {
            System.out.println("Status: Not Completed");
        }

        System.out.println("--------------------");
    }
 }