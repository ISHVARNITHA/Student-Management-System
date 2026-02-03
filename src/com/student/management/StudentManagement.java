package com.student.management;

import java.util.ArrayList;
import java.util.Scanner;
public class StudentManagement {
	ArrayList<Student> students = new ArrayList<>();
	Scanner sc = new Scanner(System.in);
	public void addStudent() {
		System.out.print("Enter ID: ");
		int id = sc.nextInt();
		System.out.print("Enter Name: ");
		String name = sc.next();
		System.out.print("Enter Age: ");
		int age = sc.nextInt();
		System.out.print("Enter Department: ");
		String department = sc.next();
		System.out.print("Enter Marks: ");
		double marks= sc.nextDouble();
		
		Student s = new Student(id, name, age, department, marks);
		students.add(s);
		System.out.println("Student added Sucessfully!!");
	}
	
	public void viewStudents() {
		if(students.isEmpty()) {
			System.out.println("No Students Available");
			return;
		}
		for(Student s : students) {
			s.displayStudent();
		}
	}
	
	public void updateStudent() {
		System.out.println("Enter Student ID to update:  ");
		int id = sc.nextInt();
		
		for(Student s : students) {
			if(s.getId()==id) {
				System.out.print("Enter new Name: ");
				s.setName(sc.next());
				
				System.out.print("Enter new Age: ");
				s.setAge(sc.nextInt());
				
				System.out.print("Enter new Department: ");
				s.setDepartment(sc.next());
				
				System.out.print("Enter new Marks: ");
				s.setMarks(sc.nextDouble());
				
				System.out.println("Students Updated Sucessfully!!");
				return;
			}
		}
		System.out.println("Student not found");
	}
	
	public void deleteStudent() {
		System.out.println("Enter Student ID to delete: ");
		int id = sc.nextInt();
		
		for(Student s : students) {
			if(s.getId()==id) {
				students.remove(s);
				System.out.println("Student deleted Sucessfully!!");
				return;
			}
		}
		System.out.println("Student not found!!");
	}
}
