package com.example.SpringStudent.Service;

import java.util.List;
import java.util.Optional;

import com.example.SpringStudent.Entity.Student;

public interface StudentFace {

	
    List<Student> getStudents();

    Student findStudent(Long id);

    Student saveStudent(Student student);

    Student updateStudent(Long id, Student student);

    void deleteStudent(Long id);
}
