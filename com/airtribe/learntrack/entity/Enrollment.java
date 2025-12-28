package com.airtribe.learntrack.entity;


import java.time.LocalDate;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.enums.EnrollmentStatus;

public class Enrollment {
    private int id;
    private int studentId;
    private int courseId;
    private LocalDate enrollmentDate;
    private EnrollmentStatus status;

    // Constructor
    public Enrollment(int studentId, int courseId) {
        this.id = IdGenerator.generateEnrollmentId();
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrollmentDate = LocalDate.now(); // auto-assign current date
        this.status = EnrollmentStatus.ACTIVE; // default status
    }

    // Getters
    public int getId() { return id; }
    public int getStudentId() { return studentId; }
    public int getCourseId() { return courseId; }
    public LocalDate getEnrollmentDate() { return enrollmentDate; }
    public EnrollmentStatus getStatus() { return status; }

    // Status updates
    public void markCompleted() { this.status = EnrollmentStatus.COMPLETED; }
    public void markCancelled() { this.status = EnrollmentStatus.CANCELLED; }

    @Override
    public String toString() {
        return "Enrollment [id=" + id +
               ", studentId=" + studentId +
               ", courseId=" + courseId +
               ", enrollmentDate=" + enrollmentDate +
               ", status=" + status + "]";
    }
}