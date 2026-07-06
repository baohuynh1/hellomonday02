package com.example.courseapi.repository;

import com.example.courseapi.model.Course;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CourseRepository {

    private final List<Course> courses = new ArrayList<>();
    private Long nextId = 3L;

    public CourseRepository() {
        courses.add(new Course(1L, "Spring Boot Cơ Bản", "active", 1L));
        courses.add(new Course(2L, "Java Nâng Cao", "active", 2L));
    }

    public List<Course> findAll() {
        return courses;
    }

    public Course findById(Long id) {
        for (Course c : courses) {
            if (c.getId().equals(id)) {
                return c;
            }
        }
        return null;
    }

    public Course create(Course course) {
        course.setId(nextId++);
        courses.add(course);
        return course;
    }

    public Course update(Long id, Course updated) {
        Course existing = findById(id);
        if (existing == null) {
            return null;
        }
        existing.setTitle(updated.getTitle());
        existing.setStatus(updated.getStatus());
        existing.setInstructorId(updated.getInstructorId());
        return existing;
    }

    public Course deleteById(Long id) {
        Course existing = findById(id);
        if (existing == null) {
            return null;
        }
        courses.remove(existing);
        return existing;
    }
}