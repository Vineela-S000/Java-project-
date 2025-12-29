package com.edutrack.entity;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "attendance")
public class Attendance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "attendance_id")
    private Long attendanceId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;
    
    @Column(name = "attendance_date", nullable = false)
    private LocalDate date;
    
    @Column(name = "status", nullable = false, length = 10)
    private String status;
    
    public Attendance() {}
    
    public Attendance(Student student, Course course, LocalDate date, String status) {
        this.student = student;
        this.course = course;
        this.date = date;
        this.status = status;
    }
    
    // Getters and Setters
    public Long getAttendanceId() { return attendanceId; }
    public void setAttendanceId(Long attendanceId) { this.attendanceId = attendanceId; }
    
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
    
    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }
    
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    @Override
    public String toString() {
        return "Attendance{" +
                "attendanceId=" + attendanceId +
                ", studentName='" + (student != null ? student.getName() : "N/A") + '\'' +
                ", courseName='" + (course != null ? course.getCourseName() : "N/A") + '\'' +
                ", date=" + date +
                ", status='" + status + '\'' +
                '}';
    }
}