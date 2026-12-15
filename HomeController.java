
package com.practice.studentregistration.controller;

import java.time.LocalDate;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.practice.studentregistration.entity.Registration;
import com.practice.studentregistration.repository.StudentRepository;
import com.practice.studentregistration.repository.CourseRepository;
import com.practice.studentregistration.service.RegistrationService;
import com.practice.studentregistration.entity.Student;
import com.practice.studentregistration.entity.Course;


@Controller
public class HomeController {

    private final RegistrationService registrationService;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public HomeController(RegistrationService registrationService,
                          StudentRepository studentRepository,
                          CourseRepository courseRepository) {

        this.registrationService = registrationService;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    @GetMapping("/")
    public String home(
            @RequestParam(required = false) String studentName,
            @RequestParam(required = false) String courseName,
            @RequestParam(required = false) String status,
            Model model) {

        model.addAttribute("students",
                registrationService.getAllStudents());

        model.addAttribute("courses",
                registrationService.getAllCourses());

        model.addAttribute("totalStudents",
                registrationService.getTotalStudents());

        model.addAttribute("totalCourses",
                registrationService.getTotalCourses());

        model.addAttribute("totalRegistrations",
                registrationService.getTotalRegistrations());

        // Convert empty filters to null
        studentName = (studentName == null || studentName.isBlank())
                ? null : studentName;

        courseName = (courseName == null || courseName.isBlank())
                ? null : courseName;

        status = (status == null || status.isBlank())
                ? null : status;

        // Load filtered registrations
        model.addAttribute("registrations",
                registrationService.searchAndFilter(
                        studentName, courseName, status));

        model.addAttribute("studentName",
                studentName == null ? "" : studentName);

        model.addAttribute("selectedCourse",
                courseName == null ? "" : courseName);

        model.addAttribute("selectedStatus",
                status == null ? "" : status);

        return "index";
    }

    @PostMapping("/register")
    
    public String register(
            @RequestParam Integer studentId,
            @RequestParam Integer courseId,
            @RequestParam LocalDate registrationDate,
            @RequestParam Double amountPaid,
            @RequestParam String status,
            RedirectAttributes redirectAttributes) {
    	
    	if (amountPaid == null || amountPaid <= 0) {
            redirectAttributes.addFlashAttribute(
                "errorMessage",
                "Amount paid must be greater than zero."
            );
            return "redirect:/";
        }

        Registration registration = new Registration();

        registration.setStudent(
                studentRepository.findById(studentId).orElseThrow());

        registration.setCourse(
                courseRepository.findById(courseId).orElseThrow());

        registration.setRegistrationDate(registrationDate);
        registration.setAmountPaid(amountPaid);
        registration.setStatus(status);

        registrationService.saveRegistration(registration);

        redirectAttributes.addFlashAttribute(
                "successMessage", "Registration saved successfully!");

        return "redirect:/";
    }
    


		@GetMapping("/registration-report")
		public String registrationReport(
		        @RequestParam(required = false) String studentName,
		        @RequestParam(required = false) String courseName,
		        @RequestParam(required = false) String status,
		        Model model) {
		
			studentName = (studentName == null || studentName.trim().isEmpty())
			        ? null : studentName.trim();

			courseName = (courseName == null || courseName.trim().isEmpty())
			        ? null : courseName.trim();

			status = (status == null || status.trim().isEmpty())
			        ? null : status.trim();

			model.addAttribute("registrations",
			        registrationService.searchAndFilter(
			                studentName, courseName, status));
		
		    model.addAttribute("studentName", studentName);
		    model.addAttribute("courseName", courseName);
		    model.addAttribute("status", status);
		    model.addAttribute("courses", registrationService.getAllCourses());
		
		    return "registration-report";
		}
		
		@GetMapping("/delete-registration")
		public String deleteRegistration(@RequestParam Integer id) {
		    registrationService.deleteRegistration(id);
		    return "redirect:/registration-report";
		}
		
		@GetMapping("/edit-registration")
		public String editRegistration(@RequestParam Integer id, Model model) {

		    model.addAttribute("registration",
		            registrationService.getRegistrationById(id));

		    model.addAttribute("students", registrationService.getAllStudents());
		    model.addAttribute("courses", registrationService.getAllCourses());

		    return "edit-registration";
		}
		
		@PostMapping("/update-registration")
		public String updateRegistration(
		        @RequestParam Integer registrationId,
		        @RequestParam Integer studentId,
		        @RequestParam Integer courseId,
		        @RequestParam String registrationDate,
		        @RequestParam Double amountPaid,
		        @RequestParam String status) {

		    Registration registration =
		            registrationService.getRegistrationById(registrationId);
		    
		    if (registration == null) {
		        return "redirect:/registration-report";
		    }

		    Student student = studentRepository.findById(studentId).orElse(null);
		    Course course = courseRepository.findById(courseId).orElse(null);
		    
		    if (student == null || course == null) {
		        return "redirect:/registration-report";
		    }

		    registration.setStudent(student);
		    registration.setCourse(course);
		    registration.setRegistrationDate(LocalDate.parse(registrationDate));
		    registration.setAmountPaid(amountPaid);
		    
		    if (student == null || course == null) {
		        return "redirect:/registration-report";
		    }
		    
		    registration.setStatus(status);

		    registrationService.saveRegistration(registration);

		    return "redirect:/";
		}

}
