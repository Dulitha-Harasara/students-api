package com.ousl.lab.demo.student;

import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

	boolean existsByEmail(String email);

	boolean existsByStudentNumber(String studentNumber);
}
