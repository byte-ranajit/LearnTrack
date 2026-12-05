package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.EnrollmentStatus;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentService studentService = new StudentService();
    private static final CourseService courseService = new CourseService();
    private static final EnrollmentService enrollmentService =
            new EnrollmentService(studentService, courseService);

    public static void main(String[] args) {
        boolean running = true;
        System.out.println("Welcome to LearnTrack!");

        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");
            try {
                switch (choice) {
                    case 1: addStudent(); break;
                    case 2: listStudents(); break;
                    case 3: searchStudent(); break;
                    case 4: updateStudent(); break;
                    case 5: changeStudentStatus(false); break;
                    case 6: changeStudentStatus(true); break;
                    case 7: addCourse(); break;
                    case 8: listCourses(); break;
                    case 9: changeCourseStatus(); break;
                    case 10: enrollStudent(); break;
                    case 11: listStudentEnrollments(); break;
                    case 12: updateEnrollmentStatus(); break;
                    case 0:
                        running = false;
                        System.out.println("Thank you for using LearnTrack!");
                        break;
                    default:
                        System.out.println("Invalid menu option. Please choose again.");
                }
            } catch (EntityNotFoundException | IllegalStateException ex) {
                System.out.println("Error: " + ex.getMessage());
            } catch (Exception ex) {
                System.out.println("Something went wrong: " + ex.getMessage());
            }
            System.out.println();
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("========== LEARNTRACK ==========");
        System.out.println("1. Add student");
        System.out.println("2. View all students");
        System.out.println("3. Search student by ID");
        System.out.println("4. Update student");
        System.out.println("5. Deactivate student");
        System.out.println("6. Activate student");
        System.out.println("7. Add course");
        System.out.println("8. View all courses");
        System.out.println("9. Activate/Deactivate course");
        System.out.println("10. Enroll student in course");
        System.out.println("11. View enrollments for a student");
        System.out.println("12. Update enrollment status");
        System.out.println("0. Exit");
    }

    private static void addStudent() {
        String first = readText("First name: ");
        String last = readText("Last name: ");
        String email = readText("Email (leave blank if unavailable): ");
        String batch = readText("Batch: ");
        Student student = email.trim().isEmpty()
                ? studentService.addStudent(first, last, batch)
                : studentService.addStudent(first, last, email, batch);
        System.out.println("Student added: " + student);
    }

    private static void listStudents() {
        List<Student> students = studentService.listStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student student : students) System.out.println(student);
    }

    private static void searchStudent() throws EntityNotFoundException {
        int id = readInt("Student ID: ");
        System.out.println(studentService.findStudentById(id));
    }

    private static void updateStudent() throws EntityNotFoundException {
        int id = readInt("Student ID to update: ");
        Student existing = studentService.findStudentById(id);
        System.out.println("Updating: " + existing);
        String first = readText("New first name: ");
        String last = readText("New last name: ");
        String email = readText("New email: ");
        String batch = readText("New batch: ");
        studentService.updateStudent(id, first, last, email, batch);
        System.out.println("Student updated.");
    }

    private static void changeStudentStatus(boolean active) throws EntityNotFoundException {
        int id = readInt("Student ID: ");
        if (active) studentService.activateStudent(id);
        else studentService.deactivateStudent(id);
        System.out.println("Student status updated.");
    }

    private static void addCourse() {
        String name = readText("Course name: ");
        String description = readText("Description: ");
        int duration = readInt("Duration in weeks: ");
        if (duration <= 0) {
            System.out.println("Duration must be greater than zero.");
            return;
        }
        System.out.println("Course added: " + courseService.addCourse(name, description, duration));
    }

    private static void listCourses() {
        List<Course> courses = courseService.listCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }
        for (Course course : courses) System.out.println(course);
    }

    private static void changeCourseStatus() throws EntityNotFoundException {
        int id = readInt("Course ID: ");
        Course course = courseService.findCourseById(id);
        System.out.println("Current active status: " + course.isActive());
        String answer = readText("Activate this course? (yes/no): ");
        courseService.setCourseActive(id, answer.equalsIgnoreCase("yes"));
        System.out.println("Course status updated.");
    }

    private static void enrollStudent() throws EntityNotFoundException {
        int studentId = readInt("Student ID: ");
        int courseId = readInt("Course ID: ");
        System.out.println("Enrollment created: " + enrollmentService.enrollStudent(studentId, courseId));
    }

    private static void listStudentEnrollments() throws EntityNotFoundException {
        int studentId = readInt("Student ID: ");
        List<Enrollment> enrollments = enrollmentService.findEnrollmentsByStudentId(studentId);
        if (enrollments.isEmpty()) {
            System.out.println("This student has no enrollments.");
            return;
        }
        for (Enrollment enrollment : enrollments) System.out.println(enrollment);
    }

    private static void updateEnrollmentStatus() throws EntityNotFoundException {
        int id = readInt("Enrollment ID: ");
        System.out.println("1. ACTIVE  2. COMPLETED  3. CANCELLED");
        int choice = readInt("New status: ");
        EnrollmentStatus status;
        switch (choice) {
            case 1: status = EnrollmentStatus.ACTIVE; break;
            case 2: status = EnrollmentStatus.COMPLETED; break;
            case 3: status = EnrollmentStatus.CANCELLED; break;
            default:
                System.out.println("Invalid status option.");
                return;
        }
        enrollmentService.updateEnrollmentStatus(id, status);
        System.out.println("Enrollment status updated.");
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }
}
