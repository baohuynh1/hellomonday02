package com.example.courseapi.controller;

import com.example.courseapi.dto.ApiResponse;
import com.example.courseapi.model.Enrollment;
import com.example.courseapi.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    @Autowired
    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Enrollment>>> getAllEnrollments() {
        List<Enrollment> enrollments = enrollmentService.getAllEnrollments();
        return ResponseEntity.ok(
                ApiResponse.success("Lấy danh sách đăng ký học thành công", enrollments)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Enrollment>> getEnrollmentById(@PathVariable Long id) {
        Enrollment enrollment = enrollmentService.getEnrollmentById(id);
        if (enrollment == null) {
            return ResponseEntity.status(404).body(
                    ApiResponse.failure("Không tìm thấy đăng ký học với id = " + id)
            );
        }
        return ResponseEntity.ok(
                ApiResponse.success("Lấy thông tin đăng ký học thành công", enrollment)
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Enrollment>> createEnrollment(@RequestBody Enrollment enrollment) {
        Enrollment created = enrollmentService.createEnrollment(enrollment);
        return ResponseEntity.status(201).body(
                ApiResponse.success("Tạo đăng ký học thành công", created)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Enrollment>> updateEnrollment(
            @PathVariable Long id, @RequestBody Enrollment enrollment) {
        Enrollment updated = enrollmentService.updateEnrollment(id, enrollment);
        if (updated == null) {
            return ResponseEntity.status(404).body(
                    ApiResponse.failure("Không tìm thấy đăng ký học với id = " + id + " để cập nhật")
            );
        }
        return ResponseEntity.ok(
                ApiResponse.success("Cập nhật đăng ký học thành công", updated)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Enrollment>> deleteEnrollment(@PathVariable Long id) {
        Enrollment deleted = enrollmentService.deleteEnrollmentById(id);
        if (deleted == null) {
            return ResponseEntity.status(404).body(
                    ApiResponse.failure("Không tìm thấy đăng ký học với id = " + id + " để xóa")
            );
        }
        return ResponseEntity.ok(
                ApiResponse.success("Xóa đăng ký học thành công", deleted)
        );
    }
}