package com.example.SpringStudent.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.SpringStudent.Entity.Student;
import com.example.SpringStudent.Service.StudentService;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService ss;

 
    
    @GetMapping
    public List<Student> getAllStudents() {
        return ss.getStudents();
    }

   
    @GetMapping("/{id}")
    public Object getStudentById(@PathVariable Long id) {
        try {
            return ss.findStudent(id);
        } catch (Exception e) {
            return e.getMessage();
        }
    }

    
    @PostMapping
    public Student createStudent(@RequestBody Student student) {
        return ss.saveStudent(student);
    }

    
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id,
                                 @RequestBody Student student) {
        return ss.updateStudent(id, student);
    }

   
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        ss.deleteStudent(id);
        return "Student deleted successfully";
    }
}

