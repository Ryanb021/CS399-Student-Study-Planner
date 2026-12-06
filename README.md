
# Student Study Planner

## Project Description

This is my project for CS399 Software Development Practicum.

The Student Study Planner is a Java program that will help
students organize their classes and assignments.

## Project Goals

- Add classes
- Add assignments
- View assignments
- Mark assignments as completed
- Remove assignments
- Save and load information

## Tools Used

- Java
- Visual Studio Code
- Git
- GitHub

## Current Progress

### Week 1
- Created the project folder
- Created Main.java
- Created a simple menu
- Added user input using Scanner
- Tested the menu options

### Week 2 - Course Management

- Created Course.java
- Added courseName and courseCode variables
- Created a Course constructor
- Added getter methods
- Created displayCourse() method
- Used an ArrayList to store courses
- Updated Main.java to allow users to add courses
- Tested adding multiple courses


### Week 3 - Assignment Management

- Created Assignment.java
- Added assignment name, course code, and due date
- Added assignment completion status
- Created an ArrayList to store assignments
- Connected assignments to existing courses
- Added the ability to view all assignments
- Tested adding and viewing multiple assignments


### Week 4 - Assignment Completion

- Added the ability to mark assignments as completed
- Displayed assignments with numbered options
- Allowed users to select an assignment
- Added checks for invalid assignment numbers
- Prevented already completed assignments from being marked again
- Tested the assignment completion feature


### Week 5 - Remove Assignments

- Added the ability to remove assignments
- Displayed assignments with numbered options
- Used the ArrayList remove() method
- Added checks for invalid input
- Added checks for empty assignment lists
- Tested the assignment removal feature


### Week 6 - Save Data to Files

- Created FileManager.java
- Used Java File I/O
- Used FileWriter to write information
- Used try and catch to handle file errors
- Added the ability to save courses
- Added the ability to save assignments
- Saved assignment completion statuses
- Automatically saved data before exiting
- Tested the file saving feature

### Week 7 - Load Data from Files

- Used FileReader and BufferedReader
- Added the ability to load saved courses
- Added the ability to load saved assignments
- Used split() to separate saved information
- Restored assignment completion statuses
- Checked if saved files exist
- Automatically loaded data when the program starts
- Tested saving and loading information

## Current Features

1. Display the main menu
2. Read user input
3. Add a new course
4. Store multiple courses in an ArrayList
5. Display courses after adding them
6. Add assignments to existing courses
7. Enter assignment names and due dates
8. Store multiple assignments in an ArrayList
9. Check if a course exists before adding an assignment
10. View all assignments
11. Display assignment details and completion status
12. Mark assignments as completed
13. Check if an assignment is already completed
14. Handle invalid assignment numbers
15. Remove assignments
16. Check for empty assignment lists
17. Save courses to a text file
18. Save assignments to a text file
19. Save assignment completion statuses
20. Handle file writing errors
21. Automatically save data before exiting
22. Load saved courses from a text file
23. Load saved assignments from a text file
24. Restore assignment completion statuses
25. Check if saved files exist
26. Handle file reading errors
27. Automatically load data when the program starts
28. Exit the program

## How to Run

1. Open the project folder in a terminal.
2. Compile the program:

   javac Main.java

3. Run the program:

   java Main

