package com.example.SpringStudent.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.SpringStudent.Entity.Student;
import com.example.SpringStudent.Repositary.StudRepo;

@Service
public class StudentService implements StudentFace {

    @Autowired
    private StudRepo sr;

    @Override
    public List<Student> getStudents() {
        try {
            return sr.findAll();
        } catch (Exception e) {
            throw new RuntimeException("Error fetching students: " + e.getMessage());
        }
    }
    @Override
    public Student findStudent(Long id) {
        try {

            Student student = sr.findById(id).orElse(null);

            if (student == null) {
                throw new RuntimeException("Student not found with id " + id);
            }

            return student;

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public Student saveStudent(Student student) {
        try {
            return sr.save(student);
        } catch (Exception e) {
            throw new RuntimeException("Error saving student: " + e.getMessage());
        }
    }

    @Override
    public Student updateStudent(Long id, Student student) {
        try {
            Student existing = sr.findById(id).orElse(null);

            if (existing != null) {
                existing.setName(student.getName());
                existing.setEmail(student.getEmail());
                existing.setCourse(student.getCourse());
                existing.setFee(student.getFee());

                return sr.save(existing);
            } else {
                throw new RuntimeException("Student not found with id " + id);
            }

        } catch (Exception e) {
            throw new RuntimeException("Error updating student: " + e.getMessage());
        }
    }

    @Override
    public void deleteStudent(Long id) {
        try {
            sr.deleteById(id);
        } catch (Exception e) {
            throw new RuntimeException("Error deleting student with id " + id);
        }
    }
}