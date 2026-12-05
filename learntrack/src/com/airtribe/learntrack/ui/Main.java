package com.airtribe.learntrack.ui;

import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;
import com.airtribe.learntrack.entity.*;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.service.*;

public class Main {
    private final Scanner sc = new Scanner(System.in);
    private final StudentService students = new StudentService();
    private final CourseService courses = new CourseService();
    private final EnrollmentService enrollments = new EnrollmentService(students, courses);

    public static void main(String[] args) {
        new Main().run();
    }

    void run() {
        int choice;
        try {
            do {
                showMenu();
                choice = -1;
                try {
                    choice = readNumber("Choose: ");
                    if (choice >= 1 && choice <= 5) {
                        studentMenu(choice);
                    } else if (choice >= 6 && choice <= 9) {
                        courseMenu(choice);
                    } else if (choice >= 10 && choice <= 13) {
                        enrollmentMenu(choice);
                    } else if (choice != 0) {
                        System.out.println("Invalid choice, try again.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a whole number.");
                } catch (EntityNotFoundException | IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            } while (choice != 0);
        } catch (NoSuchElementException e) {
            System.out.println("\nInput ended.");
        }
        System.out.println("Goodbye!");
        sc.close();
    }

    private void showMenu() {
        System.out.println("\n--- LearnTrack ---");
        System.out.println("Students");
        System.out.println("1. Add student");
        System.out.println("2. List students");
        System.out.println("3. Find student");
        System.out.println("4. Update student");
        System.out.println("5. Deactivate student");
        System.out.println("Courses");
        System.out.println("6. Add course");
        System.out.println("7. List courses");
        System.out.println("8. Activate course");
        System.out.println("9. Deactivate course");
        System.out.println("Enrollments");
        System.out.println("10. Enroll student");
        System.out.println("11. List enrollments for student");
        System.out.println("12. Complete enrollment");
        System.out.println("13. Cancel enrollment");
        System.out.println("0. Exit");
    }

    private void studentMenu(int choice) {
        switch (choice) {
            case 1:
                enterStudentDetails(0);
                break;
            case 2:
                if (students.listStudents().isEmpty()) {
                    System.out.println("No students yet.");
                }
                for (Student student : students.listStudents()) {
                    displayStudent(student);
                }
                break;
            case 3:
                displayStudent(students.findStudentById(readNumber("Student ID: ")));
                break;
            case 4:
                Student student = students.findStudentById(readNumber("Student ID: "));
                enterStudentDetails(student.getId());
                break;
            case 5:
                students.removeStudent(readNumber("Student ID: "));
                System.out.println("Student deactivated.");
                break;
        }
    }

    private void courseMenu(int choice) {
        switch (choice) {
            case 6:
                String name = readText("Course name: ");
                String description = readText("Description: ");
                Course course = courses.addCourse(name, description, readNumber("Duration in weeks: "));
                System.out.println("Course added. ID: " + course.getId());
                break;
            case 7:
                if (courses.listCourses().isEmpty()) {
                    System.out.println("No courses yet.");
                }
                for (Course item : courses.listCourses()) {
                    System.out.println(item.getId() + " | " + item.getCourseName() + " | " + item.getDescription()
                            + " | " + item.getDurationInWeeks() + " weeks | " + activeLabel(item.isActive()));
                }
                break;
            case 8:
                courses.setCourseActive(readNumber("Course ID: "), true);
                System.out.println("Course activated.");
                break;
            case 9:
                courses.setCourseActive(readNumber("Course ID: "), false);
                System.out.println("Course deactivated.");
                break;
        }
    }

    private void enrollmentMenu(int choice) {
        switch (choice) {
            case 10:
                int studentId = readNumber("Student ID: ");
                Enrollment enrollment = enrollments.enrollStudent(studentId, readNumber("Course ID: "));
                System.out.println("Student enrolled. Enrollment ID: " + enrollment.getId());
                break;
            case 11:
                ArrayList<Enrollment> records = enrollments.listForStudent(readNumber("Student ID: "));
                if (records.isEmpty()) {
                    System.out.println("No enrollments for this student.");
                }
                for (Enrollment record : records) {
                    Course enrolledCourse = courses.findCourseById(record.getCourseId());
                    System.out.println(record.getId() + " | " + enrolledCourse.getCourseName() + " | "
                            + record.getEnrollmentDate() + " | " + record.getStatus());
                }
                break;
            case 12:
                enrollments.finishEnrollment(readNumber("Enrollment ID: "), "COMPLETED");
                System.out.println("Enrollment completed.");
                break;
            case 13:
                enrollments.finishEnrollment(readNumber("Enrollment ID: "), "CANCELLED");
                System.out.println("Enrollment cancelled.");
                break;
        }
    }

    private void enterStudentDetails(int id) {
        String firstName = readText("First name: ");
        String lastName = readText("Last name: ");
        String email = readText("Email (optional): ");
        String batch = readText("Batch: ");
        if (id == 0) {
            Student student = students.addStudent(firstName, lastName, email, batch);
            System.out.println("Student added. ID: " + student.getId());
        } else {
            students.updateStudent(id, firstName, lastName, email, batch);
            System.out.println("Student updated.");
        }
    }

    private void displayStudent(Student student) {
        Person person = student;
        System.out.println(person.getId() + " | " + person.getDisplayName() + " | "
                + person.getEmail() + " | " + activeLabel(student.isActive()));
    }

    private String activeLabel(boolean active) {
        if (active) {
            return "Active";
        }
        return "Inactive";
    }

    private String readText(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private int readNumber(String prompt) {
        return Integer.parseInt(readText(prompt));
    }
}
