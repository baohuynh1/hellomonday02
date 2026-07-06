package com.example.courseapi.repository;

import com.example.courseapi.model.Instructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InstructorRepository {

    private final List<Instructor> instructors = new ArrayList<>();
    private Long nextId = 3L; // vì đã hardcode sẵn id 1, 2

    public InstructorRepository() {
        instructors.add(new Instructor(1L, "Nguyen Van A", "a@example.com"));
        instructors.add(new Instructor(2L, "Tran Thi B", "b@example.com"));
    }

    public List<Instructor> findAll() {
        return instructors;
    }

    public Instructor findById(Long id) {
        for (Instructor i : instructors) {
            if (i.getId().equals(id)) {
                return i;
            }
        }
        return null;
    }

    public Instructor create(Instructor instructor) {
        instructor.setId(nextId++);
        instructors.add(instructor);
        return instructor;
    }

    public Instructor update(Long id, Instructor updated) {
        Instructor existing = findById(id);
        if (existing == null) {
            return null;
        }
        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        return existing;
    }

    public Instructor deleteById(Long id) {
        Instructor existing = findById(id);
        if (existing == null) {
            return null;
        }
        instructors.remove(existing);
        return existing;
    }
}