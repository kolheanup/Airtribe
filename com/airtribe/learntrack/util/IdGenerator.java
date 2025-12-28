package com.airtribe.learntrack.util;

public class IdGenerator {
    private static int studentIdCounter = 1; // starts at 1
    private static int courseIdCounter = 1;
     private static int enrollmentIdCounter = 1;

    // Generate next student ID
    public static int generateStudentId() {
        return studentIdCounter++;
    }
    // Generate next course ID
    public static int generateCourseId() {
        return courseIdCounter++;
    }
    // Generate next Enrollment ID
    public static int generateEnrollmentId() {
        return enrollmentIdCounter++;
    }


}

