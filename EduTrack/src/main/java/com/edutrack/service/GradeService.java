package com.edutrack.service;

import com.edutrack.dao.CourseDAO;
import com.edutrack.dao.GradeDAO;
import com.edutrack.dao.StudentDAO;
import com.edutrack.entity.Course;
import com.edutrack.entity.Grade;
import com.edutrack.entity.Student;

import java.util.List;

public class GradeService {
    private GradeDAO gradeDAO;
    private StudentDAO studentDAO;
    private CourseDAO courseDAO;
    
    public GradeService() {
        this.gradeDAO = new GradeDAO();
        this.studentDAO = new StudentDAO();
        this.courseDAO = new CourseDAO();
    }
    
    public void addGrade(Long studentId, Long courseId, String grade, String remarks) {
        validateGradeData(studentId, courseId, grade);
        
        Student student = studentDAO.findById(studentId);
        Course course = courseDAO.findById(courseId);
        
        if (student == null) {
            throw new RuntimeException("Student not found with ID: " + studentId);
        }
        if (course == null) {
            throw new RuntimeException("Course not found with ID: " + courseId);
        }
        
        Grade gradeEntity = new Grade(student, course, grade, remarks);
        gradeDAO.save(gradeEntity);
    }
    
    public Grade getGrade(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid grade ID");
        }
        return gradeDAO.findById(id);
    }
    
    public List<Grade> getAllGrades() {
        return gradeDAO.findAll();
    }
    
    public void updateGrade(Long id, Long studentId, Long courseId, String grade, String remarks) {
        validateGradeData(studentId, courseId, grade);
        
        Grade gradeEntity = gradeDAO.findById(id);
        if (gradeEntity == null) {
            throw new RuntimeException("Grade not found with ID: " + id);
        }
        
        Student student = studentDAO.findById(studentId);
        Course course = courseDAO.findById(courseId);
        
        if (student == null) {
            throw new RuntimeException("Student not found with ID: " + studentId);
        }
        if (course == null) {
            throw new RuntimeException("Course not found with ID: " + courseId);
        }
        
        gradeEntity.setStudent(student);
        gradeEntity.setCourse(course);
        gradeEntity.setGrade(grade);
        gradeEntity.setRemarks(remarks);
        gradeDAO.update(gradeEntity);
    }
    
    public void deleteGrade(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid grade ID");
        }
        gradeDAO.delete(id);
    }
    
    private void validateGradeData(Long studentId, Long courseId, String grade) {
        if (studentId == null || studentId <= 0) {
            throw new IllegalArgumentException("Invalid student ID");
        }
        if (courseId == null || courseId <= 0) {
            throw new IllegalArgumentException("Invalid course ID");
        }
        if (grade == null || grade.trim().isEmpty()) {
            throw new IllegalArgumentException("Grade cannot be empty");
        }
        if (!isValidGrade(grade)) {
            throw new IllegalArgumentException("Grade must be A+, A, B+, B, C+, C, D, or F");
        }
    }
    
    private boolean isValidGrade(String grade) {
        return grade.matches("^(A\\+|A|B\\+|B|C\\+|C|D|F)$");
    }
}