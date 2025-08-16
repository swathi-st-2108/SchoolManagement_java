//School Management System Project

package projects;

//import Library

import java.util.ArrayList;
import java.util.Scanner;

// Base class - Person

class Person {
    String name;
    int age;
    String SchoolName;

  //Get input from the user
    
    void getInput() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter name : ");
        name = scanner.next();
        System.out.print("Enter age : ");
        age = scanner.nextInt();
        System.out.print("Enter School Name : ");
        SchoolName = scanner.next();
        scanner.nextLine(); 
    }

// Display Output
    
    void display() {
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
    }
}

// Derived class - Student class inherits from Person class

class Student extends Person {
    String studentId;
    String course;

    // Get the input
    
    void getStudentInput() {
        Scanner scanner = new Scanner(System.in);
        getInput();
        System.out.print("Enter student ID : ");
        studentId = scanner.next();
        System.out.print("Enter Standard of the Student : ");
        course = scanner.next();
    }
 // Display Output
    
    void displayStudentDetails() {
        display();
        System.out.println("Student ID : " + studentId);
        System.out.println("Standard : " + course);
    }
}

// Derived class - Teacher class inherits from Person class

class Teacher extends Person {
    String teacherId;
    String subject;

    // Get input for Teacher
    
    void getTeacherInput() {
        Scanner scanner = new Scanner(System.in);
        getInput();
        System.out.print("Enter teacher ID : ");
        teacherId = scanner.nextLine();
        System.out.print("Enter subject : ");
        subject = scanner.nextLine();
    }

    // Display Teacher details
    
    void displayTeacherDetails() {
        display();
        System.out.println("Teacher ID : " + teacherId);
        System.out.println("Subject : " + subject);
    }
}

class School {
    private Student[] students;
    private Teacher[] teachers;
    private int studentCount;
    private int teacherCount;
    private static final int MaxStudent = 100;
    private static final int MaxTeacher = 50;

    public School() {
        students = new Student[MaxStudent];
        teachers = new Teacher[MaxTeacher];
        studentCount = 0;
        teacherCount = 0;
    }

    //Add student
    void addStudent(Student student) {
        if (studentCount < MaxStudent) {
            students[studentCount++] = student;
        } else {
            System.out.println("Cannot add more students. Maximum limit reached.");
        }
    }

    // Add teacher
    void addTeacher(Teacher teacher) {
        if (teacherCount < MaxTeacher) {
            teachers[teacherCount++] = teacher;
        } else {
            System.out.println("Cannot add more teachers. Maximum limit reached.");
        }
    }

    // Display all students
    void displayAllStudents() {
        System.out.println("\nAll Students");
        for (int i = 0; i < studentCount; i++) {
            students[i].displayStudentDetails();
            System.out.println();
        }
    }

    // Display all teachers
    void displayAllTeachers() {
        System.out.println("\nAll Teachers");
        for (int i = 0; i < teacherCount; i++) {
            teachers[i].displayTeacherDetails();
            System.out.println();
        }
    }

    // Display a student by ID
    void findStudentById(String studentId) {
        for (int i = 0; i < studentCount; i++) {
            if (students[i].studentId.equals(studentId)) {
                System.out.println("Student Found.\n");
                students[i].displayStudentDetails();
                return;
            }
        }
        System.out.println("Student with ID " + studentId + " not found.");
    }

    // Display a student by name
    void findStudentByName(String name) {
        for (int i = 0; i < studentCount; i++) {
            if (students[i].name.equalsIgnoreCase(name)) {
                System.out.println("Student Found.\n");
                students[i].displayStudentDetails();
                return;
            }
        }
        System.out.println("Student with name " + name + " not found.");
    }

    // Display a teacher by ID
    void findTeacherById(String teacherId) {
        for (int i = 0; i < teacherCount; i++) {
            if (teachers[i].teacherId.equals(teacherId)) {
                System.out.println("Teacher Found.\n");
                teachers[i].displayTeacherDetails();
                return;
            }
        }
        System.out.println("Teacher with ID " + teacherId + " not found.");
    }

    // Display a teacher by name
    void findTeacherByName(String name) {
        for (int i = 0; i < teacherCount; i++) {
            if (teachers[i].name.equalsIgnoreCase(name)) {
                System.out.println("Teacher Found.\n");
                teachers[i].displayTeacherDetails();
                return;
            }
        }
        System.out.println("Teacher with name " + name + " not found.");
    }
}

//SchoolManagement class 

class SchoolManagement {
 School school;
 Scanner scanner;

 public SchoolManagement() {
     school = new School();
     scanner = new Scanner(System.in);
 }

 // Switch case to Execute
 
 void showMenu() {
     int choice;
     do {
         System.out.println("\nSchool Management System\n");
         System.out.println("\t1. Add Student");
         System.out.println("\t2. Add Teacher");
         System.out.println("\t3. Display All Students");
         System.out.println("\t4. Display All Teachers");
         System.out.println("\t5. Display All");
         System.out.println("\t6. Find Student");
         System.out.println("\t7. Find Teacher");
         System.out.println("\t8. Exit\n");
         System.out.print("Enter your choice : ");
         choice = scanner.nextInt();
         scanner.nextLine(); 

         switch (choice) {
             case 1:
                 addStudent();
                 break;
             case 2:
                 addTeacher();
                 break;
             case 3:
                 school.displayAllStudents();
                 break;
             case 4:
                 school.displayAllTeachers();
                 break;
             case 5:
            	 school.displayAllStudents();
            	 school.displayAllTeachers();
            	 break;
             case 6:
                 findStudent();
                 break;
             case 7:
                 findTeacher();
                 break;
             case 8:
                 System.out.println("Exit the School Management System.");
                 break;
             default:
                 System.out.println("Invalid choice! Please try again.");
         }
     } while (choice != 8);
 }

 // Add student
 void addStudent() {
     Student student = new Student();
     System.out.println("\nEnter student details");
     student.getStudentInput();
     school.addStudent(student);
     System.out.println("\nStudent Added Successfully.");
 }

 // Add teacher
 void addTeacher() {
     Teacher teacher = new Teacher();
     System.out.println("\nEnter teacher details");
     teacher.getTeacherInput();
     school.addTeacher(teacher);
     System.out.println("Teacher Added Successfully");
 }

 // Display a student by ID or name
 void findStudent() {
     System.out.print("\nEnter student ID or name: ");
     String input = scanner.nextLine();
     if (input.matches("\\d+")) { 
         school.findStudentById(input);
     } else {
         school.findStudentByName(input);
     }
 }

 // Display a teacher by ID or name
 void findTeacher() {
     System.out.print("\nEnter teacher ID or name: ");
     String input = scanner.nextLine();
     if (input.matches("\\d+")) { 
         school.findTeacherById(input);
     } else {
         school.findTeacherByName(input);
     }
 }
}

//Main class 

public class Main {
 public static void main(String[] args) {
     SchoolManagement management = new SchoolManagement();
     management.showMenu();
 }
}



