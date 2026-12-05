package com.airtribe.learntrack.service;

import java.util.ArrayList;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

public class StudentService {
    private final ArrayList<Student> students = new ArrayList<>();

    public ArrayList<Student> listStudents() {
        return new ArrayList<>(students);
    }

    public Student findStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        throw new EntityNotFoundException("Student ID " + id + " was not found.");
    }

    public Student addStudent(String firstName, String lastName, String batch) {
        return addStudent(firstName, lastName, "", batch);
    }

    public Student addStudent(String firstName, String lastName, String email, String batch) {
        checkDetails(firstName, lastName, batch);
        Student student = new Student(IdGenerator.getNextStudentId(), firstName, lastName, email, batch);
        students.add(student);
        return student;
    }

    public void updateStudent(int id, String firstName, String lastName, String email, String batch) {
        Student student = findStudentById(id);
        checkDetails(firstName, lastName, batch);
        student.setFirstName(firstName);
        student.setLastName(lastName);
        student.setEmail(email);
        student.setBatch(batch);
    }

    public void removeStudent(int id) {
        findStudentById(id).setActive(false);
    }

    private void checkDetails(String firstName, String lastName, String batch) {
        if (firstName.isEmpty() || lastName.isEmpty() || batch.isEmpty()) {
            throw new IllegalArgumentException("First name, last name and batch are required.");
        }
    }
}
