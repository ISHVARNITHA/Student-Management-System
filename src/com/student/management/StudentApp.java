package com.student.management;

import java.util.Scanner;

public class StudentApp {

	public static void main(String[] args) {
		StudentManagement sm = new StudentManagement();
        Scanner sc = new Scanner(System.in);
		
		while(true) {
			 System.out.println("\n===== Student Management System =====");
	         System.out.println("1. Add Student");
	         System.out.println("2. View All Students");
	         System.out.println("3. Update Student");
	         System.out.println("4. Delete Student");
	         System.out.println("5. Exit");
	         System.out.print("Enter your choice: ");
	         
	         int choice = sc.nextInt();
	         
	         switch(choice) {
	         	case 1:
	         		sm.addStudent();
	         		break;
	         	case 2:
	         		sm.viewStudents();
	         		break;
	         	case 3:
	         		sm.updateStudent();
	         		break;
	         	case 4:
	         		sm.deleteStudent();
	         		break;
	         	case 5:
	         		System.out.println("Thank You! Program Exited.");
	         		sc.close();
	         		System.exit(0);
	         	default:
	         		System.out.println("Invalid choice.Try Again.");
	         }
		}

	}

}
