package com.example.studentapi.service;

import com.example.studentapi.exception.StudentNotFoundException;
import com.example.studentapi.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    private final List<Student> students = new ArrayList<>();
    private Long nextId = 1L;

    public StudentService() {
        students.add(new Student(nextId++, "SV001", "Nguyen Van A", "Computer Science", 3.2));
        students.add(new Student(nextId++, "SV002", "Tran Thi B", "Software Engineering", 3.7));
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public Student getStudentById(Long id) {
        return students.stream()
                .filter(student -> student.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new StudentNotFoundException(id));
    }

    public Student createStudent(Student student) {
        validateStudent(student);

        student.setId(nextId++);
        students.add(student);

        return student;
    }

    public Student updateStudent(Long id, Student updatedStudent) {
        validateStudent(updatedStudent);

        Student existingStudent = getStudentById(id);

        existingStudent.setStudentCode(updatedStudent.getStudentCode());
        existingStudent.setFullName(updatedStudent.getFullName());
        existingStudent.setMajor(updatedStudent.getMajor());
        existingStudent.setGpa(updatedStudent.getGpa());

        return existingStudent;
    }

    public void deleteStudent(Long id) {
        Student existingStudent = getStudentById(id);
        students.remove(existingStudent);
    }

    private void validateStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student body must not be null");
        }

        if (student.getStudentCode() == null || student.getStudentCode().isBlank()) {
            throw new IllegalArgumentException("studentCode must not be blank");
        }

        if (student.getFullName() == null || student.getFullName().isBlank()) {
            throw new IllegalArgumentException("fullName must not be blank");
        }

        if (student.getMajor() == null || student.getMajor().isBlank()) {
            throw new IllegalArgumentException("major must not be blank");
        }

        if (student.getGpa() == null || student.getGpa() < 0 || student.getGpa() > 4.0) {
            throw new IllegalArgumentException("gpa must be between 0 and 4.0");
        }
    }
}
