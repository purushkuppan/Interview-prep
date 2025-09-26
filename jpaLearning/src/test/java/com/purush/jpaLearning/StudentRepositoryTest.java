package com.purush.jpaLearning;

import com.purush.jpaLearning.entity.Guardian;
import com.purush.jpaLearning.entity.Student;
import com.purush.jpaLearning.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class StudentRepositoryTest {

    @Autowired
    private StudentRepository studentRepository;

    @Test
    public void createStudent() {
        Guardian guardian = Guardian.builder()
                .name("Kuppan")
                .emailId("puru@gmail.com")
                .mobile("1234567890")
                .build();

        Student student = Student.builder()
                .firstName("Purush")
                .lastName("Kuppan")
                .emailId("purushkuppan3@gmail.com")
                .guardian(guardian)
                .build();
        studentRepository.save(student);
    }

    @Test
    public void printAllStudents() {
        studentRepository.findAll().forEach(System.out::println);
    }

}