package com.practice.studentregistration.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.practice.studentregistration.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Integer> {

}