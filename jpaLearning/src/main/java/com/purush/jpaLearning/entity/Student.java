package com.purush.jpaLearning.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Table(name = "tbl_student" , uniqueConstraints = @UniqueConstraint(name = "email", columnNames = {"email_address"}))
public class Student {

    @Id
    @SequenceGenerator(name = "student_sequence", sequenceName = "student_sequence" , allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "student_sequence")
    private long studentId;
    private String firstName;
    private String lastName;

    @Column(unique = true, nullable = false, name = "email_address")
    private String emailId;

    @Embedded
    private Guardian guardian;

}
