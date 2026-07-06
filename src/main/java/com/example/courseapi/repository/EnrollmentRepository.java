package com.example.courseapi.repository;

import com.example.courseapi.model.Enrollment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EnrollmentRepository {

    private final List<Enrollment> enrollments = new ArrayList<>();
    private Long nextId = 3L;

    public EnrollmentRepository() {
        enrollments.add(new Enrollment(1L, "Le Van C", 1L));
        enrollments.add(new Enrollment(2L, "Pham Thi D", 2L));
    }

    public List<Enrollment> findAll() {
        return enrollments;
    }

    public Enrollment findById(Long id) {
        for (Enrollment e : enrollments) {
            if (e.getId().equals(id)) {
                return e;
            }
        }
        return null;
    }

    public Enrollment create(Enrollment enrollment) {
        enrollment.setId(nextId++);
        enrollments.add(enrollment);
        return enrollment;
    }

    public Enrollment update(Long id, Enrollment updated) {
        Enrollment existing = findById(id);
        if (existing == null) {
            return null;
        }
        existing.setStudentName(updated.getStudentName());
        existing.setCourseId(updated.getCourseId());
        return existing;
    }

    public Enrollment deleteById(Long id) {
        Enrollment existing = findById(id);
        if (existing == null) {
            return null;
        }
        enrollments.remove(existing);
        return existing;
    }
}