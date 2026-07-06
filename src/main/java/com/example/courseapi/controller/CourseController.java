package com.example.courseapi.controller;

import com.example.courseapi.dto.ApiResponse;
import com.example.courseapi.model.Course;
import com.example.courseapi.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    @Autowired
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Course>>> getAllCourses() {
        List<Course> courses = courseService.getAllCourses();
        return ResponseEntity.ok(
                ApiResponse.success("Lấy danh sách khóa học thành công", courses)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> getCourseById(@PathVariable Long id) {
        Course course = courseService.getCourseById(id);
        if (course == null) {
            return ResponseEntity.status(404).body(
                    ApiResponse.failure("Không tìm thấy khóa học với id = " + id)
            );
        }
        return ResponseEntity.ok(
                ApiResponse.success("Lấy thông tin khóa học thành công", course)
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Course>> createCourse(@RequestBody Course course) {
        Course created = courseService.createCourse(course);
        return ResponseEntity.status(201).body(
                ApiResponse.success("Tạo khóa học thành công", created)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> updateCourse(
            @PathVariable Long id, @RequestBody Course course) {
        Course updated = courseService.updateCourse(id, course);
        if (updated == null) {
            return ResponseEntity.status(404).body(
                    ApiResponse.failure("Không tìm thấy khóa học với id = " + id + " để cập nhật")
            );
        }
        return ResponseEntity.ok(
                ApiResponse.success("Cập nhật khóa học thành công", updated)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> deleteCourse(@PathVariable Long id) {
        Course deleted = courseService.deleteCourseById(id);
        if (deleted == null) {
            return ResponseEntity.status(404).body(
                    ApiResponse.failure("Không tìm thấy khóa học với id = " + id + " để xóa")
            );
        }
        return ResponseEntity.ok(
                ApiResponse.success("Xóa khóa học thành công", deleted)
        );
    }
}