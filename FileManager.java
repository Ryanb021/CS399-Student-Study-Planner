import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class FileManager {
    
    // Save courses to a text file
    public static void saveCourses(ArrayList<Course> courses) {

        try (FileWriter writer = new FileWriter("courses.txt")) {

            for (Course course : courses) {

                writer.write(

                    course.getCourseName() + ", " + 
                    course.getCourseCode() + "\n"
                );
            }

            System.out.println("Courses saved successfully!");
        
        } catch (IOException e) {

            System.out.println("Error saving courses.");
        }
    }

    // Save assignments to a file
    public static void saveAssignments(ArrayList<Assignment> assignments) {

        try (FileWriter writer = new FileWriter("assignments.txt")) {

            for (Assignment assignment : assignments) {

                writer.write(
                    assignment.getAssignmentName() + ", " +
                    assignment.getCourseCode() + ", " +
                    assignment.getDueDate() + ", " + 
                    assignment.isCompleted() + "\n"
                );
            }

            System.out.println("Assignments saved successfully!");

        } catch (IOException e) {

            System.out.println("Error saving assignments.");
        }
    }
}
