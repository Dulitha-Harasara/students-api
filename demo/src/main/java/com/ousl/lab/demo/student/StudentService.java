package com.ousl.lab.demo.student;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class StudentService {

	private final StudentRepository studentRepository;

	public StudentService(StudentRepository studentRepository) {
		this.studentRepository = studentRepository;
	}

	public List<Student> findAll() {
		return studentRepository.findAll();
	}

	public Student findById(Long id) {
		return studentRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found with id: " + id));
	}

	public Student create(Student student) {
		if (studentRepository.existsByEmail(student.getEmail())) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists: " + student.getEmail());
		}
		if (studentRepository.existsByStudentNumber(student.getStudentNumber())) {
			throw new ResponseStatusException(HttpStatus.CONFLICT,
					"Student number already exists: " + student.getStudentNumber());
		}
		student.setId(null);
		return studentRepository.save(student);
	}

	public Student update(Long id, Student updated) {
		Student existing = findById(id);

		if (!existing.getEmail().equals(updated.getEmail()) && studentRepository.existsByEmail(updated.getEmail())) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists: " + updated.getEmail());
		}
		if (!existing.getStudentNumber().equals(updated.getStudentNumber())
				&& studentRepository.existsByStudentNumber(updated.getStudentNumber())) {
			throw new ResponseStatusException(HttpStatus.CONFLICT,
					"Student number already exists: " + updated.getStudentNumber());
		}

		existing.setFirstName(updated.getFirstName());
		existing.setLastName(updated.getLastName());
		existing.setEmail(updated.getEmail());
		existing.setStudentNumber(updated.getStudentNumber());
		existing.setCourse(updated.getCourse());
		existing.setAcademicYear(updated.getAcademicYear());

		return studentRepository.save(existing);
	}

	public void delete(Long id) {
		if (!studentRepository.existsById(id)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found with id: " + id);
		}
		studentRepository.deleteById(id);
	}
}
