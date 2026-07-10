package com.cognizant.mvc;

public class MVCTest {

    public static void main(String[] args) {

        // Create Model
        Student student = new Student("Akanksha", 101, "A");

        // Create View
        StudentView view = new StudentView();

        // Create Controller
        StudentController controller = new StudentController(student, view);

        System.out.println("Initial Student Details:\n");
        controller.updateView();

        System.out.println();

        // Update Student Details
        controller.setStudentName("Rahul");
        controller.setStudentGrade("A+");

        System.out.println("Updated Student Details:\n");
        controller.updateView();
    }
}