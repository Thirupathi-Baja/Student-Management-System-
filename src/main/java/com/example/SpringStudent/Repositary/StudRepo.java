package com.example.SpringStudent.Repositary;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.SpringStudent.Entity.Student;

public interface StudRepo extends JpaRepository<Student, Long> {

	Student save(Long id);
}


