package com.edutrack;

import com.edutrack.entity.Attendance;
import com.edutrack.entity.Course;
import com.edutrack.entity.Grade;
import com.edutrack.entity.Student;
import com.edutrack.service.AttendanceService;
import com.edutrack.service.CourseService;
import com.edutrack.service.GradeService;
import com.edutrack.service.StudentService;
import com.edutrack.util.HibernateUtil;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class EduTrackApp {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentService studentService = new StudentService();
    private static final CourseService courseService = new CourseService();
    private static final GradeService gradeService = new GradeService();
    private static final AttendanceService attendanceService = new AttendanceService();
    
    public static void main(String[] args) {
        System.out.println("=== EduTrack: Student Records Manager ===");
        System.out.println("Welcome to Student Information Portal");
        
        try {
            while (true) {
                showMainMenu();
                int choice = getIntInput("Enter your choice: ");
                
                switch (choice) {
                    case 1:
                        studentManagement();
                        break;
                    case 2:
                        courseManagement();
                        break;
                    case 3:
                        gradeManagement();
                        break;
                    case 4:
                        attendanceManagement();
                        break;
                    case 5:
                        System.out.println("Thank you for using EduTrack!");
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            }
        } catch (Exception e) {
            System.err.println("Application error: " + e.getMessage());
        } finally {
            HibernateUtil.shutdown();
            scanner.close();
        }
    }
    
    private static void showMainMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Grade Management");
        System.out.println("4. Attendance Management");
        System.out.println("5. Exit");
    }
    
    private static void studentManagement() {
        while (true) {
            System.out.println("\n=== STUDENT MANAGEMENT ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. View Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Back to Main Menu");
            
            int choice = getIntInput("Enter your choice: ");
            
            try {
                switch (choice) {
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        viewAllStudents();
                        break;
                    case 3:
                        viewStudentById();
                        break;
                    case 4:
                        updateStudent();
                        break;
                    case 5:
                        deleteStudent();
                        break;
                    case 6:
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
    }
    
    private static void courseManagement() {
        while (true) {
            System.out.println("\n=== COURSE MANAGEMENT ===");
            System.out.println("1. Add Course");
            System.out.println("2. View All Courses");
            System.out.println("3. View Course by ID");
            System.out.println("4. Update Course");
            System.out.println("5. Delete Course");
            System.out.println("6. Back to Main Menu");
            
            int choice = getIntInput("Enter your choice: ");
            
            try {
                switch (choice) {
                    case 1:
                        addCourse();
                        break;
                    case 2:
                        viewAllCourses();
                        break;
                    case 3:
                        viewCourseById();
                        break;
                    case 4:
                        updateCourse();
                        break;
                    case 5:
                        deleteCourse();
                        break;
                    case 6:
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
    }
    
    private static void gradeManagement() {
        while (true) {
            System.out.println("\n=== GRADE MANAGEMENT ===");
            System.out.println("1. Add Grade");
            System.out.println("2. View All Grades");
            System.out.println("3. View Grade by ID");
            System.out.println("4. Update Grade");
            System.out.println("5. Delete Grade");
            System.out.println("6. Back to Main Menu");
            
            int choice = getIntInput("Enter your choice: ");
            
            try {
                switch (choice) {
                    case 1:
                        addGrade();
                        break;
                    case 2:
                        viewAllGrades();
                        break;
                    case 3:
                        viewGradeById();
                        break;
                    case 4:
                        updateGrade();
                        break;
                    case 5:
                        deleteGrade();
                        break;
                    case 6:
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
    }
    
    private static void attendanceManagement() {
        while (true) {
            System.out.println("\n=== ATTENDANCE MANAGEMENT ===");
            System.out.println("1. Add Attendance");
            System.out.println("2. View All Attendance");
            System.out.println("3. View Attendance by ID");
            System.out.println("4. Update Attendance");
            System.out.println("5. Delete Attendance");
            System.out.println("6. Back to Main Menu");
            
            int choice = getIntInput("Enter your choice: ");
            
            try {
                switch (choice) {
                    case 1:
                        addAttendance();
                        break;
                    case 2:
                        viewAllAttendance();
                        break;
                    case 3:
                        viewAttendanceById();
                        break;
                    case 4:
                        updateAttendance();
                        break;
                    case 5:
                        deleteAttendance();
                        break;
                    case 6:
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
    }
    
    // Student CRUD operations
    private static void addStudent() {
        System.out.println("\n--- Add New Student ---");
        String name = getStringInput("Enter student name: ");
        int age = getIntInput("Enter student age: ");
        String gender = getStringInput("Enter gender (Male/Female/Other): ");
        String email = getStringInput("Enter email: ");
        String phone = getStringInput("Enter phone: ");
        String department = getStringInput("Enter department: ");
        
        studentService.addStudent(name, age, gender, email, phone, department);
        System.out.println("Student added successfully!");
    }
    
    private static void viewAllStudents() {
        System.out.println("\n--- All Students ---");
        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            for (Student student : students) {
                System.out.println(student);
            }
        }
    }
    
    private static void viewStudentById() {
        long id = getLongInput("Enter student ID: ");
        Student student = studentService.getStudent(id);
        if (student != null) {
            System.out.println(student);
        } else {
            System.out.println("Student not found.");
        }
    }
    
    private static void updateStudent() {
        long id = getLongInput("Enter student ID to update: ");
        Student student = studentService.getStudent(id);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        
        System.out.println("Current student: " + student);
        String name = getStringInput("Enter new name: ");
        int age = getIntInput("Enter new age: ");
        String gender = getStringInput("Enter new gender: ");
        String email = getStringInput("Enter new email: ");
        String phone = getStringInput("Enter new phone: ");
        String department = getStringInput("Enter new department: ");
        
        studentService.updateStudent(id, name, age, gender, email, phone, department);
        System.out.println("Student updated successfully!");
    }
    
    private static void deleteStudent() {
        long id = getLongInput("Enter student ID to delete: ");
        studentService.deleteStudent(id);
        System.out.println("Student deleted successfully!");
    }
    
    // Course CRUD operations
    private static void addCourse() {
        System.out.println("\n--- Add New Course ---");
        String courseName = getStringInput("Enter course name: ");
        int credits = getIntInput("Enter credits: ");
        String semester = getStringInput("Enter semester: ");
        
        courseService.addCourse(courseName, credits, semester);
        System.out.println("Course added successfully!");
    }
    
    private static void viewAllCourses() {
        System.out.println("\n--- All Courses ---");
        List<Course> courses = courseService.getAllCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
        } else {
            for (Course course : courses) {
                System.out.println(course);
            }
        }
    }
    
    private static void viewCourseById() {
        long id = getLongInput("Enter course ID: ");
        Course course = courseService.getCourse(id);
        if (course != null) {
            System.out.println(course);
        } else {
            System.out.println("Course not found.");
        }
    }
    
    private static void updateCourse() {
        long id = getLongInput("Enter course ID to update: ");
        Course course = courseService.getCourse(id);
        if (course == null) {
            System.out.println("Course not found.");
            return;
        }
        
        System.out.println("Current course: " + course);
        String courseName = getStringInput("Enter new course name: ");
        int credits = getIntInput("Enter new credits: ");
        String semester = getStringInput("Enter new semester: ");
        
        courseService.updateCourse(id, courseName, credits, semester);
        System.out.println("Course updated successfully!");
    }
    
    private static void deleteCourse() {
        long id = getLongInput("Enter course ID to delete: ");
        courseService.deleteCourse(id);
        System.out.println("Course deleted successfully!");
    }
    
    // Grade CRUD operations
    private static void addGrade() {
        System.out.println("\n--- Add New Grade ---");
        long studentId = getLongInput("Enter student ID: ");
        long courseId = getLongInput("Enter course ID: ");
        String grade = getStringInput("Enter grade (A+, A, B+, B, C+, C, D, F): ");
        String remarks = getStringInput("Enter remarks (optional): ");
        
        gradeService.addGrade(studentId, courseId, grade, remarks);
        System.out.println("Grade added successfully!");
    }
    
    private static void viewAllGrades() {
        System.out.println("\n--- All Grades ---");
        List<Grade> grades = gradeService.getAllGrades();
        if (grades.isEmpty()) {
            System.out.println("No grades found.");
        } else {
            for (Grade grade : grades) {
                System.out.println(grade);
            }
        }
    }
    
    private static void viewGradeById() {
        long id = getLongInput("Enter grade ID: ");
        Grade grade = gradeService.getGrade(id);
        if (grade != null) {
            System.out.println(grade);
        } else {
            System.out.println("Grade not found.");
        }
    }
    
    private static void updateGrade() {
        long id = getLongInput("Enter grade ID to update: ");
        Grade grade = gradeService.getGrade(id);
        if (grade == null) {
            System.out.println("Grade not found.");
            return;
        }
        
        System.out.println("Current grade: " + grade);
        long studentId = getLongInput("Enter new student ID: ");
        long courseId = getLongInput("Enter new course ID: ");
        String gradeValue = getStringInput("Enter new grade: ");
        String remarks = getStringInput("Enter new remarks: ");
        
        gradeService.updateGrade(id, studentId, courseId, gradeValue, remarks);
        System.out.println("Grade updated successfully!");
    }
    
    private static void deleteGrade() {
        long id = getLongInput("Enter grade ID to delete: ");
        gradeService.deleteGrade(id);
        System.out.println("Grade deleted successfully!");
    }
    
    // Attendance CRUD operations
    private static void addAttendance() {
        System.out.println("\n--- Add New Attendance ---");
        long studentId = getLongInput("Enter student ID: ");
        long courseId = getLongInput("Enter course ID: ");
        LocalDate date = getDateInput("Enter date (yyyy-MM-dd): ");
        String status = getStringInput("Enter status (Present/Absent): ");
        
        attendanceService.addAttendance(studentId, courseId, date, status);
        System.out.println("Attendance added successfully!");
    }
    
    private static void viewAllAttendance() {
        System.out.println("\n--- All Attendance Records ---");
        List<Attendance> attendances = attendanceService.getAllAttendance();
        if (attendances.isEmpty()) {
            System.out.println("No attendance records found.");
        } else {
            for (Attendance attendance : attendances) {
                System.out.println(attendance);
            }
        }
    }
    
    private static void viewAttendanceById() {
        long id = getLongInput("Enter attendance ID: ");
        Attendance attendance = attendanceService.getAttendance(id);
        if (attendance != null) {
            System.out.println(attendance);
        } else {
            System.out.println("Attendance record not found.");
        }
    }
    
    private static void updateAttendance() {
        long id = getLongInput("Enter attendance ID to update: ");
        Attendance attendance = attendanceService.getAttendance(id);
        if (attendance == null) {
            System.out.println("Attendance record not found.");
            return;
        }
        
        System.out.println("Current attendance: " + attendance);
        long studentId = getLongInput("Enter new student ID: ");
        long courseId = getLongInput("Enter new course ID: ");
        LocalDate date = getDateInput("Enter new date (yyyy-MM-dd): ");
        String status = getStringInput("Enter new status: ");
        
        attendanceService.updateAttendance(id, studentId, courseId, date, status);
        System.out.println("Attendance updated successfully!");
    }
    
    private static void deleteAttendance() {
        long id = getLongInput("Enter attendance ID to delete: ");
        attendanceService.deleteAttendance(id);
        System.out.println("Attendance deleted successfully!");
    }
    
    // Utility methods for input handling
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
    
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
    
    private static long getLongInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                long value = Long.parseLong(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
    
    private static LocalDate getDateInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String dateStr = scanner.nextLine().trim();
                return LocalDate.parse(dateStr, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please use yyyy-MM-dd format.");
            }
        }
    }
}