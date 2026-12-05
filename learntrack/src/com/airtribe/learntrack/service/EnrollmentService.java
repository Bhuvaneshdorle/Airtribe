package com.airtribe.learntrack.service;

import java.util.ArrayList;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

public class EnrollmentService {
    private final ArrayList<Enrollment> enrollments = new ArrayList<>();
    private final StudentService students;
    private final CourseService courses;

    public EnrollmentService(StudentService students, CourseService courses) {
        this.students = students;
        this.courses = courses;
    }

    public Enrollment enrollStudent(int studentId, int courseId) {
        if (!students.findStudentById(studentId).isActive()) {
            throw new IllegalArgumentException("Student is inactive.");
        }
        if (!courses.findCourseById(courseId).isActive()) {
            throw new IllegalArgumentException("Course is inactive.");
        }
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId && enrollment.getCourseId() == courseId
                    && enrollment.getStatus().equals("ACTIVE")) {
                throw new IllegalArgumentException("Student is already enrolled in this course.");
            }
        }
        Enrollment enrollment = new Enrollment(IdGenerator.getNextEnrollmentId(), studentId, courseId);
        enrollments.add(enrollment);
        return enrollment;
    }

    public ArrayList<Enrollment> listForStudent(int studentId) {
        students.findStudentById(studentId);
        ArrayList<Enrollment> result = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId) {
                result.add(enrollment);
            }
        }
        return result;
    }

    public void finishEnrollment(int id, String status) {
        if (!status.equals("COMPLETED") && !status.equals("CANCELLED")) {
            throw new IllegalArgumentException("Choose COMPLETED or CANCELLED.");
        }
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getId() == id) {
                if (!enrollment.getStatus().equals("ACTIVE")) {
                    throw new IllegalArgumentException("Enrollment is already closed.");
                }
                enrollment.setStatus(status);
                return;
            }
        }
        throw new EntityNotFoundException("Enrollment ID " + id + " was not found.");
    }
}
