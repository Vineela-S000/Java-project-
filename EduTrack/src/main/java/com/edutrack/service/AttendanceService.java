package com.edutrack.service;

import com.edutrack.dao.AttendanceDAO;
import com.edutrack.dao.CourseDAO;
import com.edutrack.dao.StudentDAO;
import com.edutrack.entity.Attendance;
import com.edutrack.entity.Course;
import com.edutrack.entity.Student;

import java.time.LocalDate;
import java.util.List;

public class AttendanceService {
    private AttendanceDAO attendanceDAO;
    private StudentDAO studentDAO;
    private CourseDAO courseDAO;
    
    public AttendanceService() {
        this.attendanceDAO = new AttendanceDAO();
        this.studentDAO = new StudentDAO();
        this.courseDAO = new CourseDAO();
    }
    
    public void addAttendance(Long studentId, Long courseId, LocalDate date, String status) {
        validateAttendanceData(studentId, courseId, date, status);
        
        Student student = studentDAO.findById(studentId);
        Course course = courseDAO.findById(courseId);
        
        if (student == null) {
            throw new RuntimeException("Student not found with ID: " + studentId);
        }
        if (course == null) {
            throw new RuntimeException("Course not found with ID: " + courseId);
        }
        
        Attendance attendance = new Attendance(student, course, date, status);
        attendanceDAO.save(attendance);
    }
    
    public Attendance getAttendance(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid attendance ID");
        }
        return attendanceDAO.findById(id);
    }
    
    public List<Attendance> getAllAttendance() {
        return attendanceDAO.findAll();
    }
    
    public void updateAttendance(Long id, Long studentId, Long courseId, LocalDate date, String status) {
        validateAttendanceData(studentId, courseId, date, status);
        
        Attendance attendance = attendanceDAO.findById(id);
        if (attendance == null) {
            throw new RuntimeException("Attendance not found with ID: " + id);
        }
        
        Student student = studentDAO.findById(studentId);
        Course course = courseDAO.findById(courseId);
        
        if (student == null) {
            throw new RuntimeException("Student not found with ID: " + studentId);
        }
        if (course == null) {
            throw new RuntimeException("Course not found with ID: " + courseId);
        }
        
        attendance.setStudent(student);
        attendance.setCourse(course);
        attendance.setDate(date);
        attendance.setStatus(status);
        attendanceDAO.update(attendance);
    }
    
    public void deleteAttendance(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Invalid attendance ID");
        }
        attendanceDAO.delete(id);
    }
    
    private void validateAttendanceData(Long studentId, Long courseId, LocalDate date, String status) {
        if (studentId == null || studentId <= 0) {
            throw new IllegalArgumentException("Invalid student ID");
        }
        if (courseId == null || courseId <= 0) {
            throw new IllegalArgumentException("Invalid course ID");
        }
        if (date == null) {
            throw new IllegalArgumentException("Date cannot be null");
        }
        if (status == null || (!status.equalsIgnoreCase("Present") && !status.equalsIgnoreCase("Absent"))) {
            throw new IllegalArgumentException("Status must be Present or Absent");
        }
    }
}