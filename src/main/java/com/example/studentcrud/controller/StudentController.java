package com.example.studentcrud.controller;

import com.example.studentcrud.dto.ApiResponse;
import com.example.studentcrud.dto.StudentDto;
import com.example.studentcrud.model.Gender;
import com.example.studentcrud.model.Student;
import com.example.studentcrud.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
@Tag(name = "Student Management", description = "APIs for managing student records")
@CrossOrigin(origins = "*")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Operation(summary = "Get all students", description = "Retrieve a list of all students")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Successfully retrieved list of students",
                    content = @Content(mediaType = "application/json", 
                    schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "204", description = "No students found")
    })
    @GetMapping
    public ResponseEntity<ApiResponse<List<Student>>> getAllStudents() {
        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body(ApiResponse.success("No students found"));
        }
        return ResponseEntity.ok(ApiResponse.success("Students retrieved successfully", students));
    }

    @Operation(summary = "Get student by ID", description = "Retrieve a specific student by their ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Successfully retrieved student",
                    content = @Content(mediaType = "application/json", 
                    schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Student not found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Student>> getStudentById(
            @Parameter(description = "ID of the student to retrieve", example = "1")
            @PathVariable Long id) {
        Optional<Student> student = studentService.getStudentById(id);
        if (student.isPresent()) {
            return ResponseEntity.ok(ApiResponse.success("Student retrieved successfully", student.get()));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Student not found with ID: " + id, "Student with ID " + id + " not found"));
        }
    }

    @Operation(summary = "Get student by email", description = "Retrieve a specific student by their email")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Successfully retrieved student",
                    content = @Content(mediaType = "application/json", 
                    schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Student not found")
    })
    @GetMapping("/email/{email}")
    public ResponseEntity<ApiResponse<Student>> getStudentByEmail(
            @Parameter(description = "Email of the student to retrieve", example = "john.doe@example.com")
            @PathVariable String email) {
        Optional<Student> student = studentService.getStudentByEmail(email);
        if (student.isPresent()) {
            return ResponseEntity.ok(ApiResponse.success("Student retrieved successfully", student.get()));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Student not found with email: " + email, "Student with email " + email + " not found"));
        }
    }

    @Operation(summary = "Create a new student", description = "Create a new student record")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "201", description = "Student created successfully",
                    content = @Content(mediaType = "application/json", 
                    schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input data"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Student with email already exists")
    })
    @PostMapping
    public ResponseEntity<ApiResponse<Student>> createStudent(
            @Parameter(description = "Student data to create")
            @Valid @RequestBody StudentDto studentDto) {
        try {
            Student createdStudent = studentService.createStudent(studentDto);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success("Student created successfully", createdStudent));
        } catch (RuntimeException e) {
            if (e.getMessage().contains("already exists")) {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body(ApiResponse.error("Student with email already exists", e.getMessage()));
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(ApiResponse.error("Invalid input data", e.getMessage()));
            }
        }
    }

    @Operation(summary = "Update an existing student", description = "Update a student record by ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Student updated successfully",
                    content = @Content(mediaType = "application/json", 
                    schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400", description = "Invalid input data"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Student not found"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "409", description = "Student with email already exists")
    })
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Student>> updateStudent(
            @Parameter(description = "ID of the student to update", example = "1")
            @PathVariable Long id,
            @Parameter(description = "Updated student data")
            @Valid @RequestBody StudentDto studentDto) {
        try {
            Student updatedStudent = studentService.updateStudent(id, studentDto);
            return ResponseEntity.ok(ApiResponse.success("Student updated successfully", updatedStudent));
        } catch (RuntimeException e) {
            if (e.getMessage().contains("not found")) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.error("Student not found with ID: " + id, "Student with ID " + id + " not found"));
            } else if (e.getMessage().contains("already exists")) {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body(ApiResponse.error("Student with email already exists", e.getMessage()));
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(ApiResponse.error("Invalid input data", e.getMessage()));
            }
        }
    }

    @Operation(summary = "Delete a student", description = "Delete a student record by ID")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Student deleted successfully"),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "404", description = "Student not found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteStudent(
            @Parameter(description = "ID of the student to delete", example = "1")
            @PathVariable Long id) {
        try {
            studentService.deleteStudent(id);
            return ResponseEntity.ok(ApiResponse.success("Student deleted successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Student not found with ID: " + id, "Student with ID " + id + " not found"));
        }
    }

    @Operation(summary = "Search students by name", description = "Search students by first name or last name")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Successfully retrieved matching students",
                    content = @Content(mediaType = "application/json", 
                    schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "204", description = "No students found matching the search criteria")
    })
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<Student>>> searchStudentsByName(
            @Parameter(description = "Name to search for", example = "John")
            @RequestParam String name) {
        List<Student> students = studentService.searchStudentsByName(name);
        if (students.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body(ApiResponse.success("No students found matching: " + name));
        }
        return ResponseEntity.ok(ApiResponse.success("Students found successfully", students));
    }

    @Operation(summary = "Get students by gender", description = "Retrieve students filtered by gender")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Successfully retrieved students by gender",
                    content = @Content(mediaType = "application/json", 
                    schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "204", description = "No students found for the specified gender")
    })
    @GetMapping("/gender/{gender}")
    public ResponseEntity<ApiResponse<List<Student>>> getStudentsByGender(
            @Parameter(description = "Gender to filter by", example = "MALE")
            @PathVariable Gender gender) {
        List<Student> students = studentService.getStudentsByGender(gender);
        if (students.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body(ApiResponse.success("No students found for gender: " + gender));
        }
        return ResponseEntity.ok(ApiResponse.success("Students retrieved successfully by gender", students));
    }

    @Operation(summary = "Get students with GPA greater than", description = "Retrieve students with GPA above specified value")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Successfully retrieved students with high GPA",
                    content = @Content(mediaType = "application/json", 
                    schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "204", description = "No students found with GPA greater than specified value")
    })
    @GetMapping("/gpa/greater-than")
    public ResponseEntity<ApiResponse<List<Student>>> getStudentsWithGpaGreaterThan(
            @Parameter(description = "Minimum GPA value", example = "3.5")
            @RequestParam Double gpa) {
        List<Student> students = studentService.getStudentsWithGpaGreaterThan(gpa);
        if (students.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body(ApiResponse.success("No students found with GPA greater than: " + gpa));
        }
        return ResponseEntity.ok(ApiResponse.success("Students with high GPA retrieved successfully", students));
    }

    @Operation(summary = "Get students with GPA between range", description = "Retrieve students with GPA within specified range")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Successfully retrieved students within GPA range",
                    content = @Content(mediaType = "application/json", 
                    schema = @Schema(implementation = ApiResponse.class))),
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "204", description = "No students found within the specified GPA range")
    })
    @GetMapping("/gpa/between")
    public ResponseEntity<ApiResponse<List<Student>>> getStudentsWithGpaBetween(
            @Parameter(description = "Minimum GPA value", example = "3.0")
            @RequestParam Double minGpa,
            @Parameter(description = "Maximum GPA value", example = "4.0")
            @RequestParam Double maxGpa) {
        List<Student> students = studentService.getStudentsWithGpaBetween(minGpa, maxGpa);
        if (students.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body(ApiResponse.success("No students found with GPA between " + minGpa + " and " + maxGpa));
        }
        return ResponseEntity.ok(ApiResponse.success("Students within GPA range retrieved successfully", students));
    }

    @Operation(summary = "Get student statistics", description = "Get various statistics about students")
    @ApiResponses(value = {
        @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "200", description = "Successfully retrieved student statistics")
    })
    @GetMapping("/statistics")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getStudentStatistics() {
        Map<String, Object> statistics = new HashMap<>();
        statistics.put("totalStudents", studentService.getTotalStudentCount());
        statistics.put("maleStudents", studentService.getStudentCountByGender(Gender.MALE));
        statistics.put("femaleStudents", studentService.getStudentCountByGender(Gender.FEMALE));
        statistics.put("otherStudents", studentService.getStudentCountByGender(Gender.OTHER));
        return ResponseEntity.ok(ApiResponse.success("Student statistics retrieved successfully", statistics));
    }
} 