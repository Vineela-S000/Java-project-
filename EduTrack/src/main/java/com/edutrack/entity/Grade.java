package com.edutrack.entity;

import javax.persistence.*;

@Entity
@Table(name = "grades")
public class Grade {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "grade_id")
    private Long gradeId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;
    
    @Column(name = "grade", nullable = false, length = 5)
    private String grade;
    
    @Column(name = "remarks", length = 255)
    private String remarks;
    
    public Grade() {}
    
    public Grade(Student student, Course course, String grade, String remarks) {
        this.student = student;
        this.course = course;
        this.grade = grade;
        this.remarks = remarks;
    }
    
    // Getters and Setters
    public Long getGradeId() { return gradeId; }
    public void setGradeId(Long gradeId) { this.gradeId = gradeId; }
    
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
    
    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }
    
    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }
    
    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
    
    @Override
    public String toString() {
        return "Grade{" +
                "gradeId=" + gradeId +
                ", studentName='" + (student != null ? student.getName() : "N/A") + '\'' +
                ", courseName='" + (course != null ? course.getCourseName() : "N/A") + '\'' +
                ", grade='" + grade + '\'' +
                ", remarks='" + remarks + '\'' +
                '}';
    }
}