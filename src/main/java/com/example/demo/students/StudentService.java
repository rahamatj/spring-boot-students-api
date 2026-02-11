package com.example.demo.students;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getStudents() {
        return studentRepository.findAll();
    }

    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    public Optional<Student> getStudentById(Long studentId) {

        return studentRepository.findById(studentId);
    }

    public Student updateStudent(Long studentId, Student newStudent) {
        Student existingStudent = studentRepository.findById(studentId).orElseThrow(
                () -> new RuntimeException("User not found")
        );

        existingStudent.setName(newStudent.getName());
        existingStudent.setDob(newStudent.getDob());
        existingStudent.setAge(newStudent.getAge());

        return studentRepository.save(existingStudent);
    }

    public void deleteStudent(@PathVariable Long studentId) {
        studentRepository.deleteById(studentId);
    }
}
