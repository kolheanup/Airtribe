package com.airtribe.learntrack;

import java.util.Scanner;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.exception.EntityNotFoundException;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static StudentService studentService = new StudentService();
	private static CourseService courseService = new CourseService();
    private static EnrollmentService enrollmentService = new EnrollmentService();



    public static void main(String[] args) {
        int choice = -1;
        while (choice != 0) {
            try {
                System.out.println("\n--- Main Menu ---");
                System.out.println("1. Student Management");
                System.out.println("2. Course Management");
                System.out.println("3. Enrollment Management");
                System.out.println("0. Exit");
                System.out.print("Enter choice: ");
                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1 -> studentMenu();
                    case 2 -> courseMenu();
                    case 3 -> enrollmentMenu();
                    case 0 -> System.out.println("Goodbye!");
                    default -> System.out.println("Invalid option.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private static void studentMenu() {
        System.out.println("\n--- Student Management ---");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Deactivate Student");
        System.out.print("Enter choice: ");
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1 -> {
                             System.out.print("Enter First Name: ");
                            String firstName = scanner.nextLine();

                            System.out.print("Enter Last Name: ");
                            String lastName = scanner.nextLine();

                            System.out.print("Enter Email: ");
                            String email = scanner.nextLine();

                            System.out.print("Enter Batch: ");
                            String batch = scanner.nextLine();
    // Use the constructor without ID
    Student student = new Student(firstName, lastName, email, batch);

    studentService.addStudent(student);
    System.out.println("Student added.(active by default)");
}

                case 2 -> studentService.getAllStudents().forEach(System.out::println);
                case 3 -> {
                    System.out.print("Enter ID: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    try {
                        System.out.println(studentService.findStudentById(id));
                    } catch (EntityNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case 4 -> {
                    System.out.print("Enter ID: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    try {
                        Student s = studentService.findStudentById(id);
                        s.deactivate();
                        System.out.println("Student deactivated.");
                    } catch (EntityNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                }
                default -> System.out.println("Invalid option.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
        }
    }
	private static void courseMenu() {
    System.out.println("\n--- Course Management ---");
    System.out.println("1. Add Course");
    System.out.println("2. View All Courses");
    System.out.println("3. Activate Course");
    System.out.println("4. Deactivate Course");
    System.out.print("Enter choice: ");

    try {
        int choice = Integer.parseInt(scanner.nextLine());
        switch (choice) {
            case 1 -> {
                System.out.print("Enter Course Title: ");
                String title = scanner.nextLine();
                System.out.print("Enter Course Description: ");
                String description = scanner.nextLine();
                System.out.print("Is Active? (true/false): ");
                boolean active = Boolean.parseBoolean(scanner.nextLine());

                Course course = new Course(title, description, active);
                courseService.addCourse(course);
                System.out.println("Course added.");
            }
            case 2 -> courseService.getAllCourses().forEach(System.out::println);
            case 3 -> {
                System.out.print("Enter Course ID to activate: ");
                int id = Integer.parseInt(scanner.nextLine());
                try {
                    Course c = courseService.findCourseById(id);
                    c.activate();
                    System.out.println("Course activated.");
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
            }
            case 4 -> {
                System.out.print("Enter Course ID to deactivate: ");
                int id = Integer.parseInt(scanner.nextLine());
                try {
                    Course c = courseService.findCourseById(id);
                    c.deactivate();
                    System.out.println("Course deactivated.");
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
            }
            default -> System.out.println("Invalid option.");
        }
    } catch (NumberFormatException e) {
        System.out.println("Invalid input. Please enter a number.");
    }
}
private static void enrollmentMenu() {
    System.out.println("\n--- Enrollment Management ---");
    System.out.println("1. Enroll a Student in a Course");
    System.out.println("2. View Enrollments for a Student");
    System.out.println("3. Mark Enrollment as Completed");
    System.out.println("4. Mark Enrollment as Cancelled");
    System.out.print("Enter choice: ");

    try {
        int choice = Integer.parseInt(scanner.nextLine());
        switch (choice) {
            case 1 -> {
                System.out.print("Enter Student ID: ");
                int studentId = Integer.parseInt(scanner.nextLine());
                System.out.print("Enter Course ID: ");
                int courseId = Integer.parseInt(scanner.nextLine());

                Enrollment enrollment = new Enrollment(studentId, courseId);
                enrollmentService.enrollStudent(enrollment);
                System.out.println("Student enrolled in course on " + enrollment.getEnrollmentDate());
            }
            case 2 -> {
                System.out.print("Enter Student ID: ");
                int studentId = Integer.parseInt(scanner.nextLine());
                enrollmentService.getEnrollmentsByStudent(studentId)
                        .forEach(System.out::println);
            }
            case 3 -> {
                System.out.print("Enter Enrollment ID to mark completed: ");
                int id = Integer.parseInt(scanner.nextLine());
                try {
                    Enrollment e = enrollmentService.findEnrollmentById(id);
                    e.markCompleted();
                    System.out.println("Enrollment marked as COMPLETED.");
                } catch (Exception ex) {
                    System.out.println(ex.getMessage());
                }
            }
            case 4 -> {
                System.out.print("Enter Enrollment ID to cancel: ");
                int id = Integer.parseInt(scanner.nextLine());
                try {
                    Enrollment e = enrollmentService.findEnrollmentById(id);
                    e.markCancelled();
                    System.out.println("Enrollment marked as CANCELLED.");
                } catch (Exception ex) {
                    System.out.println(ex.getMessage());
                }
            }
            default -> System.out.println("Invalid option.");
        }
    } catch (NumberFormatException e) {
        System.out.println("Invalid input. Please enter a number.");
    }
}
}