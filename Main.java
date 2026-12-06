import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // Create Scanner to read user input
        Scanner input = new Scanner(System.in);

        // Create ArrayList to store courses
        ArrayList<Course> courses = new ArrayList<>();
        ArrayList<Assignment> assignments = new ArrayList<>();

        // Load previously saved information
        FileManager.loadCourses(courses);
        FileManager.loadAssignments(assignments);

        // Store user' menu choice
        int choice = 0;

        // Display the menu until the user exits
        while (choice != 6) {

            System.out.println();
            System.out.println("===== Student Study Planner =====");
            System.out.println("1. Add Class");
            System.out.println("2. Add Assignment");
            System.out.println("3. View Assignments");
            System.out.println("4. Mark Assignment Complete");
            System.out.println("5. Remove Assignment");
            System.out.println("6. Exit");
            System.out.println("Enter your choice: ");

            // Check if the user entered a number
            if (input.hasNextInt()) {
                choice = input.nextInt();
                input.nextLine(); // Clear leftover line
            } else {
                System.out.println("Please enter a number.");
                input.next();
                continue;
            }

            // Check the user's menu choice
            switch (choice) {

                case 1:

                    // Ask for course information
                    System.out.print("Enter course name: ");
                    String name = input.nextLine();

                    System.out.print("Enter course code: ");
                    String code =  input.nextLine();

                    // Create new Course object
                    Course newCourse = new Course(name, code);

                    // Add the course to the ArrayList
                    courses.add(newCourse);

                    System.out.println("Course added succcessfully!");

                    // Display all courses
                    System.out.println();
                    System.out.println("Your Courses: ");

                    for (Course course : courses) {
                        course.displayCourse();
                    }

                    break;

                case 2:
                    // Check if any courses exist
                    if (courses.isEmpty()) {
                        System.out.println("Please add a class first.");
                        break;
                    }

                    // Show available courses
                    System.out.println("\nAvalailable Courses: ");

                    for (Course course : courses) {
                        course.displayCourse();
                    }

                    // Ask for assignment information
                    System.out.println("Enter assignment name: ");
                    String assignmentName = input.nextLine();

                    System.out.println("Enter course code: ");
                    String assignmentCode = input.nextLine();

                    // Check if the course code exists:
                    boolean courseFound = false;

                    for (Course course : courses) {
                        if (course.getCourseCode()
                            .equalsIgnoreCase(assignmentCode)) {
                        courseFound = true;
                        assignmentCode = course.getCourseCode();
                        break;
                    }

                }
                    if (!courseFound) {
                        System.out.println("Course not found.");
                        break;
                    }

                    System.out.print("Enter due date (YYYY-MM-DD): ");
                    String dueDate = input.nextLine();

                    // Create and store the assignment
                    Assignment newAssignment = new Assignment(
                            assignmentName,
                            assignmentCode,
                            dueDate
                    );

                    assignments.add(newAssignment);

                    System.out.println("Assignment added successfully!");
                    break;

                case 3:
                    // Display all assignments
                    if (assignments.isEmpty()) {
                        System.out.println("No assignments found.");
                    } else {
                        System.out.println("\nYour Assignments:");

                        for (Assignment assignment : assignments) {
                            assignment.displayAssignment();
                        }
                    }

                    break;

                case 4:
                    // Check if there are assignments
                    if (assignments.isEmpty()) {
                        System.out.println("No assignments found.");
                        break;
                    }

                    // Display assignments with numbers
                    System.out.println("\nYour Assignments:");

                    for (int i = 0; i < assignments.size(); i++) {

                        Assignment assignment = assignments.get(i);

                        System.out.println(
                            (i + 1) + ". " +
                            assignment.getAssignmentName() +
                            " - " + assignment.getCourseCode()
                        );
                    }

                    // Ask user to select an assignment
                    System.out.print("Enter assignment number to complete: ");

                    if (!input.hasNext()) {
                        System.out.println("Please enter a valid number.");
                        input.nextLine();
                        break;
                    }

                    int assignmentNumber = input.nextInt();
                    input.nextLine();

                    // Check if the number is valid
                    if (assignmentNumber < 1 || assignmentNumber > assignments.size()) {

                        System.out.println("Invalid assignment number.");

                    } else {

                        // Get the selected assignment
                        Assignment selectedAssignment =
                            assignments.get(assignmentNumber - 1);

                        // Check if already completed
                        if (selectedAssignment.isCompleted()) {
                            
                            System.out.println("Assignment is already completed.");

                        } else {

                            // Mark the assignment as completed
                            selectedAssignment.markCompleted();

                            System.out.println(
                                "Assignment as completed."
                            );
                        }
                    }
                    
                    break;

                case 5:
                    // Check if there are assignments
                    if (assignments.isEmpty()) {
                        System.out.println("No assignments found.");
                        break;

                    }
                        // Display assignments with numbers
                        System.out.println("\nYour Assignments:");

                        for (int i = 0; i < assignments.size(); i++) {

                            Assignment assignment = assignments.get(i);

                            System.out.println(
                                (i + 1) + ". " + assignment.getAssignmentName() + " - " + assignment.getCourseCode()
                            );
                        }

                        // Ask which assignment to remove
                        System.out.print("Enter assignment number to remove: ");

                        // Check if input is a number
                        if (!input.hasNextInt()) {
                            System.out.println("Please enter a valid number.");
                            input.nextLine();
                            break;
                        }

                        int removeNumber = input.nextInt();
                        input.nextLine();

                        // Check if the assignment number is valid
                        if (removeNumber < 1 || removeNumber > assignments.size()) {

                            System.out.println("Invalid assignment number.");
                        
                        } else {

                            // Remove the selected assignment
                            assignments.remove(removeNumber - 1);

                            System.out.println("Assignment removed successfully!");
                        }

                        break;

                case 6:
                    // Save courses and assignments before exiting
                    FileManager.saveCourses(courses);
                    FileManager.saveAssignments(assignments);

                    System.out.println("Goodbye!");
                    break;
            }
        }

        input.close();
    }
}