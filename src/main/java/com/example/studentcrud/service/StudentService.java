package com.example.studentcrud.service;

import com.example.studentcrud.dto.StudentDto;
import com.example.studentcrud.model.Gender;
import com.example.studentcrud.model.Student;
import com.example.studentcrud.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    /**
     * Get all students
     */
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    /**
     * Get student by ID
     */
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    /**
     * Get student by email
     */
    public Optional<Student> getStudentByEmail(String email) {
        return studentRepository.findByEmail(email);
    }

    /**
     * Create a new student
     */
    public Student createStudent(StudentDto studentDto) {
        // Check if email already exists
        if (studentRepository.existsByEmail(studentDto.getEmail())) {
            throw new RuntimeException("Student with email " + studentDto.getEmail() + " already exists");
        }

        Student student = new Student();
        student.setFirstName(studentDto.getFirstName());
        student.setLastName(studentDto.getLastName());
        student.setEmail(studentDto.getEmail());
        student.setDateOfBirth(studentDto.getDateOfBirth());
        student.setPhoneNumber(studentDto.getPhoneNumber());
        student.setAddress(studentDto.getAddress());
        student.setGender(studentDto.getGender());
        student.setGpa(studentDto.getGpa());

        return studentRepository.save(student);
    }

    /**
     * Update an existing student
     */
    public Student updateStudent(Long id, StudentDto studentDto) {
        Optional<Student> existingStudent = studentRepository.findById(id);
        if (existingStudent.isEmpty()) {
            throw new RuntimeException("Student with ID " + id + " not found");
        }

        Student student = existingStudent.get();
        
        // Check if email is being changed and if it already exists
        if (!student.getEmail().equals(studentDto.getEmail()) && 
            studentRepository.existsByEmail(studentDto.getEmail())) {
            throw new RuntimeException("Student with email " + studentDto.getEmail() + " already exists");
        }

        student.setFirstName(studentDto.getFirstName());
        student.setLastName(studentDto.getLastName());
        student.setEmail(studentDto.getEmail());
        student.setDateOfBirth(studentDto.getDateOfBirth());
        student.setPhoneNumber(studentDto.getPhoneNumber());
        student.setAddress(studentDto.getAddress());
        student.setGender(studentDto.getGender());
        student.setGpa(studentDto.getGpa());

        return studentRepository.save(student);
    }

    /**
     * Delete a student
     */
    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new RuntimeException("Student with ID " + id + " not found");
        }
        studentRepository.deleteById(id);
    }

    /**
     * Search students by name
     */
    public List<Student> searchStudentsByName(String name) {
        return studentRepository.findByFirstNameOrLastNameContainingIgnoreCase(name);
    }

    /**
     * Get students by gender
     */
    public List<Student> getStudentsByGender(Gender gender) {
        return studentRepository.findByGender(gender);
    }

    /**
     * Get students with GPA greater than specified value
     */
    public List<Student> getStudentsWithGpaGreaterThan(Double gpa) {
        return studentRepository.findByGpaGreaterThan(gpa);
    }

    /**
     * Get students with GPA between min and max values
     */
    public List<Student> getStudentsWithGpaBetween(Double minGpa, Double maxGpa) {
        return studentRepository.findByGpaBetween(minGpa, maxGpa);
    }

    /**
     * Get count of students by gender
     */
    public long getStudentCountByGender(Gender gender) {
        return studentRepository.countByGender(gender);
    }

    /**
     * Get total count of students
     */
    public long getTotalStudentCount() {
        return studentRepository.count();
    }
} 