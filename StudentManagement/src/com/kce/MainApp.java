package com.kce;
import java.util.*;

//Student Model
class Student {
 int id;
 String name;
 String email;
 String course;
 float gpa;

 Student(int id, String name, String email, String course, float gpa) {
     this.id = id;
     this.name = name;
     this.email = email;
     this.course = course;
     this.gpa = gpa;
 }

 // Convert to JSON format (like Spring Boot)
 public String toJson() {
     return "{ \"id\": " + id +
            ", \"name\": \"" + name + "\"" +
            ", \"email\": \"" + email + "\"" +
            ", \"course\": \"" + course + "\"" +
            ", \"gpa\": " + gpa + " }";
 }
}

//Main Application
public class MainApp {

 static List<Student> students = new ArrayList<>();
 static Scanner sc = new Scanner(System.in);

 public static void main(String[] args) {

     int choice;

     do {
         System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
         System.out.println("1. POST /students (Add)");
         System.out.println("2. GET /students (View All)");
         System.out.println("3. PUT /students/{id} (Update)");
         System.out.println("4. DELETE /students/{id}");
         System.out.println("5. Exit");

         System.out.print("Enter choice: ");
         choice = sc.nextInt();

         switch (choice) {
             case 1: addStudent(); break;
             case 2: getAllStudents(); break;
             case 3: updateStudent(); break;
             case 4: deleteStudent(); break;
             case 5: System.out.println("Server Stopped..."); break;
             default: System.out.println("Invalid request!");
         }

     } while (choice != 5);
 }

 // POST
 static void addStudent() {
     System.out.println("\n--- POST /students ---");

     System.out.print("Enter ID: ");
     int id = sc.nextInt();
     sc.nextLine();

     System.out.print("Enter Name: ");
     String name = sc.nextLine();

     System.out.print("Enter Email: ");
     String email = sc.nextLine();

     System.out.print("Enter Course: ");
     String course = sc.nextLine();

     System.out.print("Enter GPA: ");
     float gpa = sc.nextFloat();

     students.add(new Student(id, name, email, course, gpa));

     System.out.println("{ \"message\": \"Student Added Successfully\" }");
 }

 // GET
 static void getAllStudents() {
     System.out.println("\n--- GET /students ---");

     if (students.isEmpty()) {
         System.out.println("[]");
         return;
     }

     System.out.println("[");
     for (int i = 0; i < students.size(); i++) {
         System.out.print("  " + students.get(i).toJson());
         if (i != students.size() - 1) System.out.print(",");
         System.out.println();
     }
     System.out.println("]");
 }

 // PUT
 static void updateStudent() {
     System.out.println("\n--- PUT /students/{id} ---");

     System.out.print("Enter ID: ");
     int id = sc.nextInt();

     for (Student s : students) {
         if (s.id == id) {
             sc.nextLine();

             System.out.print("Enter New Name: ");
             s.name = sc.nextLine();

             System.out.print("Enter New Email: ");
             s.email = sc.nextLine();

             System.out.print("Enter New Course: ");
             s.course = sc.nextLine();

             System.out.print("Enter New GPA: ");
             s.gpa = sc.nextFloat();

             System.out.println("{ \"message\": \"Student Updated Successfully\" }");
             return;
         }
     }

     System.out.println("{ \"error\": \"Student Not Found\" }");
 }

 // DELETE
 static void deleteStudent() {
     System.out.println("\n--- DELETE /students/{id} ---");

     System.out.print("Enter ID: ");
     int id = sc.nextInt();

     Iterator<Student> it = students.iterator();
     while (it.hasNext()) {
         Student s = it.next();
         if (s.id == id) {
             it.remove();
             System.out.println("{ \"message\": \"Deleted Successfully\" }");
             return;
         }
     }

     System.out.println("{ \"error\": \"Student Not Found\" }");
 }
}