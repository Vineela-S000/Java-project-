package com.edutrack.service;

import com.edutrack.dao.CourseDAO;
import com.edutrack.entity.Course;

import java.util.List;

public class CourseService {
    private CourseDAO courseDAO;
    
    public CourseService() {
        this.courseDAO = new CourseDAO();
    }
    
    public void addCourse(String courseName, Integer credits, String semester) {
        validateCourseData(courseName, credits, semester);
        Course course = new Course(courseName, credits, semester);
        courseDAO.save(course);
    }
    
    public Course getCourse(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid course ID");
        }
        return courseDAO.findById(id);
    }
    
    public List<Course> getAllCourses() {
        return courseDAO.findAll();
    }
    
    public void updateCourse(Long id, String courseName, Integer credits, String semester) {
        validateCourseData(courseName, credits, semester);
        Course course = courseDAO.findById(id);
        if (course == null) {
            throw new RuntimeException("Course not found with ID: " + id);
        }
        course.setCourseName(courseName);
        course.setCredits(credits);
        course.setSemester(semester);
        courseDAO.update(course);
    }
    
    public void deleteCourse(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid course ID");
        }
        courseDAO.delete(id);
    }
    
    private void validateCourseData(String courseName, Integer credits, String semester) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty");
        }
        if (credits == null || credits < 1 || credits > 10) {
            throw new IllegalArgumentException("Credits must be between 1 and 10");
        }
        if (semester == null || semester.trim().isEmpty()) {
            throw new IllegalArgumentException("Semester cannot be empty");
        }
    }
}