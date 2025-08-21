package com.example.studentcrud.repository;

import com.example.studentcrud.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    /**
     * Find student by email
     */
    Optional<Student> findByEmail(String email);

    /**
     * Find students by first name
     */
    List<Student> findByFirstNameContainingIgnoreCase(String firstName);

    /**
     * Find students by last name
     */
    List<Student> findByLastNameContainingIgnoreCase(String lastName);

    /**
     * Find students by first name or last name
     */
    @Query("SELECT s FROM Student s WHERE LOWER(s.firstName) LIKE LOWER(CONCAT('%', :name, '%')) OR LOWER(s.lastName) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Student> findByFirstNameOrLastNameContainingIgnoreCase(@Param("name") String name);

    /**
     * Find students with GPA greater than specified value
     */
    List<Student> findByGpaGreaterThan(Double gpa);

    /**
     * Find students with GPA between min and max values
     */
    List<Student> findByGpaBetween(Double minGpa, Double maxGpa);

    /**
     * Check if student exists by email
     */
    boolean existsByEmail(String email);

    /**
     * Find students by gender
     */
    List<Student> findByGender(com.example.studentcrud.model.Gender gender);

    /**
     * Count students by gender
     */
    long countByGender(com.example.studentcrud.model.Gender gender);
} 