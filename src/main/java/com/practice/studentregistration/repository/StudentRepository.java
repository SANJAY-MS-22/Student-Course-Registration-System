package com.practice.studentregistration.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.practice.studentregistration.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}