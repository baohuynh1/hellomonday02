package com.example.courseapi.controller;

import com.example.courseapi.dto.ApiResponse;
import com.example.courseapi.model.Instructor;
import com.example.courseapi.service.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/instructors")
public class InstructorController {

    private final InstructorService instructorService;

    @Autowired
    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Instructor>>> getAllInstructors() {
        List<Instructor> instructors = instructorService.getAllInstructors();
        return ResponseEntity.ok(
                ApiResponse.success("Lấy danh sách giảng viên thành công", instructors)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> getInstructorById(@PathVariable Long id) {
        Instructor instructor = instructorService.getInstructorById(id);
        if (instructor == null) {
            return ResponseEntity.status(404).body(
                    ApiResponse.failure("Không tìm thấy giảng viên với id = " + id)
            );
        }
        return ResponseEntity.ok(
                ApiResponse.success("Lấy thông tin giảng viên thành công", instructor)
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Instructor>> createInstructor(@RequestBody Instructor instructor) {
        Instructor created = instructorService.createInstructor(instructor);
        return ResponseEntity.status(201).body(
                ApiResponse.success("Tạo giảng viên thành công", created)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> updateInstructor(
            @PathVariable Long id, @RequestBody Instructor instructor) {
        Instructor updated = instructorService.updateInstructor(id, instructor);
        if (updated == null) {
            return ResponseEntity.status(404).body(
                    ApiResponse.failure("Không tìm thấy giảng viên với id = " + id + " để cập nhật")
            );
        }
        return ResponseEntity.ok(
                ApiResponse.success("Cập nhật giảng viên thành công", updated)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Instructor>> deleteInstructor(@PathVariable Long id) {
        Instructor deleted = instructorService.deleteInstructorById(id);
        if (deleted == null) {
            return ResponseEntity.status(404).body(
                    ApiResponse.failure("Không tìm thấy giảng viên với id = " + id + " để xóa")
            );
        }
        return ResponseEntity.ok(
                ApiResponse.success("Xóa giảng viên thành công", deleted)
        );
    }
}