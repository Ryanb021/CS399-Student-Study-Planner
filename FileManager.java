import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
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

    
    // Load courses from a text file
    public static void loadCourses(ArrayList<Course> courses) {

        File file = new File("courses.txt");

        // Check if the file exists
        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader =
                new BufferedReader(new FileReader(file))) {

            String line;

            // Read each line from the file
            while ((line = reader.readLine()) != null) {

                String[] data = line.split(", ", -1);

                // Check if the course has two values
                if (data.length == 2) {

                    Course course = new Course(
                        data[0],
                        data[1]
                    );

                    courses.add(course);
                }
            }

            System.out.println("Courses loaded successfully!");

        } catch (IOException e) {

            System.out.println("Error loading courses.");
        }
    }


    
    // Load assignments from a text file
    public static void loadAssignments(
            ArrayList<Assignment> assignments) {

        File file = new File("assignments.txt");

        // Check if the file exists
        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader =
                new BufferedReader(new FileReader(file))) {

            String line;

            // Read each line from the file
            while ((line = reader.readLine()) != null) {

                String[] data = line.split(", ", -1);

                // Check if the assignment has four values
                if (data.length == 4) {

                    Assignment assignment = new Assignment(
                        data[0],
                        data[1],
                        data[2]
                    );

                    // Restore the completion status
                    if (data[3].equals("true")) {
                        assignment.markCompleted();
                    }

                    assignments.add(assignment);
                }
            }

            System.out.println("Assignments loaded successfully!");

        } catch (IOException e) {

            System.out.println("Error loading assignments.");
        }
    }

}
