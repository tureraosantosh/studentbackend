package com.example.studentcrud.config;

import com.example.studentcrud.dto.StudentDto;
import com.example.studentcrud.model.Gender;
import com.example.studentcrud.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private StudentService studentService;

    @Override
    public void run(String... args) throws Exception {
        // Load sample data only if no students exist
        if (studentService.getTotalStudentCount() == 0) {
            loadSampleData();
        }
    }

    private void loadSampleData() {
        // Sample Student 1
        StudentDto student1 = new StudentDto();
        student1.setFirstName("John");
        student1.setLastName("Doe");
        student1.setEmail("john.doe@example.com");
        student1.setDateOfBirth(LocalDate.of(2000, 1, 15));
        student1.setPhoneNumber("+1234567890");
        student1.setAddress("123 Main St, New York, NY 10001");
        student1.setGender(Gender.MALE);
        student1.setGpa(3.8);
        studentService.createStudent(student1);

        // Sample Student 2
        StudentDto student2 = new StudentDto();
        student2.setFirstName("Jane");
        student2.setLastName("Smith");
        student2.setEmail("jane.smith@example.com");
        student2.setDateOfBirth(LocalDate.of(1999, 5, 20));
        student2.setPhoneNumber("+1987654321");
        student2.setAddress("456 Oak Ave, Los Angeles, CA 90210");
        student2.setGender(Gender.FEMALE);
        student2.setGpa(3.9);
        studentService.createStudent(student2);

        // Sample Student 3
        StudentDto student3 = new StudentDto();
        student3.setFirstName("Michael");
        student3.setLastName("Johnson");
        student3.setEmail("michael.johnson@example.com");
        student3.setDateOfBirth(LocalDate.of(2001, 8, 10));
        student3.setPhoneNumber("+1555123456");
        student3.setAddress("789 Pine Rd, Chicago, IL 60601");
        student3.setGender(Gender.MALE);
        student3.setGpa(3.5);
        studentService.createStudent(student3);

        // Sample Student 4
        StudentDto student4 = new StudentDto();
        student4.setFirstName("Sarah");
        student4.setLastName("Williams");
        student4.setEmail("sarah.williams@example.com");
        student4.setDateOfBirth(LocalDate.of(2000, 12, 3));
        student4.setPhoneNumber("+1777888999");
        student4.setAddress("321 Elm St, Houston, TX 77001");
        student4.setGender(Gender.FEMALE);
        student4.setGpa(3.7);
        studentService.createStudent(student4);

        // Sample Student 5
        StudentDto student5 = new StudentDto();
        student5.setFirstName("David");
        student5.setLastName("Brown");
        student5.setEmail("david.brown@example.com");
        student5.setDateOfBirth(LocalDate.of(1998, 3, 25));
        student5.setPhoneNumber("+1444333222");
        student5.setAddress("654 Maple Dr, Phoenix, AZ 85001");
        student5.setGender(Gender.MALE);
        student5.setGpa(3.2);
        studentService.createStudent(student5);

        System.out.println("Sample data loaded successfully!");
    }
} 