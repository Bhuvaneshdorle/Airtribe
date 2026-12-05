package com.airtribe.learntrack.util;

public class IdGenerator {
    private static int studentIdCounter;
    private static int courseIdCounter;
    private static int enrollmentIdCounter;

    private IdGenerator() {
    }

    public static int getNextStudentId() {
        studentIdCounter++;
        return studentIdCounter;
    }

    public static int getNextCourseId() {
        courseIdCounter++;
        return courseIdCounter;
    }

    public static int getNextEnrollmentId() {
        enrollmentIdCounter++;
        return enrollmentIdCounter;
    }
}
