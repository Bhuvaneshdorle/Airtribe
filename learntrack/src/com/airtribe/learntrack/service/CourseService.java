package com.airtribe.learntrack.service;

import java.util.ArrayList;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.util.IdGenerator;

public class CourseService {
    private final ArrayList<Course> courses = new ArrayList<>();

    public ArrayList<Course> listCourses() {
        return new ArrayList<>(courses);
    }

    public Course findCourseById(int id) {
        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            }
        }
        throw new EntityNotFoundException("Course ID " + id + " was not found.");
    }

    public Course addCourse(String name, String description, int weeks) {
        if (name.isEmpty() || weeks <= 0) {
            throw new IllegalArgumentException("Enter a course name and a duration above zero.");
        }
        Course course = new Course(IdGenerator.getNextCourseId(), name, description, weeks);
        courses.add(course);
        return course;
    }

    public void setCourseActive(int id, boolean active) {
        findCourseById(id).setActive(active);
    }
}
