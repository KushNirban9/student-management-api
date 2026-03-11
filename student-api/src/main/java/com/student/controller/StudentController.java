package com.student.controller;

import java.util.List;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
public class StudentController {

   private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @GetMapping("/api/students")
    public List<Student> getAllStudents(){

        return studentService.getAllStudents();
    }
   @GetMapping("/api/students/{id}")
    public Student getStudentById(@PathVariable Long id){
        return studentService.getStudentById(id);
   }

   @GetMapping("/api/students/paginated")
   public Page<Student> getStudentsPaginated(
           @RequestParam(defaultValue ="0") int page,
           @RequestParam(defaultValue = "5") int size){
        return studentService.getStudentsPaginated(page,size);
   }

   @GetMapping("/api/students/search")
   public List<Student> searchStudents(@RequestParam String name){
        return studentService.searchByName(name);
   }

   @PostMapping("/api/students")
    public Student addStudent(@Valid @RequestBody Student student){
        return studentService.addStudent(student);
   }

   @DeleteMapping("/api/students/{id}")
    public String deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
        return "Student with id " + id + "deleted successfully!";
   }

   @PutMapping("api/students/{id}")
    public Student updateStudent(@PathVariable Long id,@Valid @RequestBody Student updatedStudent){
        return studentService.updateStudent(id,updatedStudent);
   }

}
