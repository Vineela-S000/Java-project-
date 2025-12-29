package com.edutrack.service;

import com.edutrack.dao.StudentDAO;
import com.edutrack.entity.Student;

import java.util.List;

public class StudentService {
    private StudentDAO studentDAO;
    
    public StudentService() {
        this.studentDAO = new StudentDAO();
    }
    
    public void addStudent(String name, Integer age, String gender, String email, String phone, String department) {
        validateStudentData(name, age, gender, email, department);
        Student student = new Student(name, age, gender, email, phone, department);
        studentDAO.save(student);
    }
    
    public Student getStudent(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid student ID");
        }
        return studentDAO.findById(id);
    }
    
    public List<Student> getAllStudents() {
        return studentDAO.findAll();
    }
    
    public void updateStudent(Long id, String name, Integer age, String gender, String email, String phone, String department) {
        validateStudentData(name, age, gender, email, department);
        Student student = studentDAO.findById(id);
        if (student == null) {
            throw new RuntimeException("Student not found with ID: " + id);
        }
        student.setName(name);
        student.setAge(age);
        student.setGender(gender);
        student.setEmail(email);
        student.setPhone(phone);
        student.setDepartment(department);
        studentDAO.update(student);
    }
    
    public void deleteStudent(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid student ID");
        }
        studentDAO.delete(id);
    }
    
    private void validateStudentData(String name, Integer age, String gender, String email, String department) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty");
        }
        if (age == null || age < 16 || age > 100) {
            throw new IllegalArgumentException("Age must be between 16 and 100");
        }
        if (gender == null || (!gender.equalsIgnoreCase("Male") && !gender.equalsIgnoreCase("Female") && !gender.equalsIgnoreCase("Other"))) {
            throw new IllegalArgumentException("Gender must be Male, Female, or Other");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email format");
        }
        if (department == null || department.trim().isEmpty()) {
            throw new IllegalArgumentException("Department cannot be empty");
        }
    }
}