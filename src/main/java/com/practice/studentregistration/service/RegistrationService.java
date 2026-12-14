package com.practice.studentregistration.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.practice.studentregistration.entity.Student;
import com.practice.studentregistration.entity.Course;
import com.practice.studentregistration.repository.StudentRepository;
import com.practice.studentregistration.repository.CourseRepository;
import com.practice.studentregistration.entity.Registration;
import com.practice.studentregistration.repository.RegistrationRepository;

@Service
public class RegistrationService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final RegistrationRepository registrationRepository;

    public RegistrationService(StudentRepository studentRepository,
            CourseRepository courseRepository,
            RegistrationRepository registrationRepository) {

this.studentRepository = studentRepository;
this.courseRepository = courseRepository;
this.registrationRepository = registrationRepository;
}

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }
    public Registration saveRegistration(Registration registration) {
        return registrationRepository.save(registration);
    }
    
    public List<Registration> getAllRegistrations() {
        return registrationRepository.findAll();
    }
    
    public List<Registration> searchRegistrations(String studentName) {
        return registrationRepository
                .findByStudentStudentNameContainingIgnoreCase(studentName);
    }
    
    public List<Registration> filterByCourse(String courseName) {
        return registrationRepository.findByCourseCourseName(courseName);
    }
    
    public List<Registration> filterByStatus(String status) {
        return registrationRepository.findByStatus(status);
    }
    
    public List<Registration> getRegistrationsSortedByDate() {
        return registrationRepository.findAllByOrderByRegistrationDateDesc();
    }
    
    public void deleteRegistration(Integer id) {
        registrationRepository.deleteById(id);
    }
    
    public Registration getRegistrationById(Integer id) {
        return registrationRepository.findById(id).orElse(null);
    }
    
    public long getTotalStudents() {
        return studentRepository.count();
    }

    public long getTotalCourses() {
        return courseRepository.count();
    }

    public long getTotalRegistrations() {
        return registrationRepository.count();
    }
    
    public List<Registration> searchAndFilter(
            String studentName,
            String courseName,
            String status) {

        return registrationRepository.searchAndFilter(
                studentName, courseName, status);
    }
}