
package com.practice.studentregistration.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.studentregistration.entity.Registration;

import org.springframework.data.jpa.repository.Query;

import org.springframework.data.repository.query.Param;

public interface RegistrationRepository extends JpaRepository<Registration, Integer> {

    List<Registration> findByStudentStudentNameContainingIgnoreCase(String studentName);

    List<Registration> findByCourseCourseName(String courseName);
    
    List<Registration> findByStatus(String status);
    
    List<Registration> findAllByOrderByRegistrationDateDesc();
    
    @Query("SELECT r FROM Registration r WHERE " +
    	       "(:studentName IS NULL OR LOWER(r.student.studentName) LIKE LOWER(CONCAT('%', :studentName, '%'))) AND " +
    	       "(:courseName IS NULL OR r.course.courseName = :courseName) AND " +
    	       "(:status IS NULL OR r.status = :status) " +
    	       "ORDER BY r.registrationDate DESC")
    	List<Registration> searchAndFilter(
    	        @Param("studentName") String studentName,
    	        @Param("courseName") String courseName,
    	        @Param("status") String status);

}
