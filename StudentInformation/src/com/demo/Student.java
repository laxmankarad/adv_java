package com.demo;

import java.util.Scanner;

public class Student {
	    int studId;
	    String name;
	    int m1, m2, m3;
	    int total;
	    double percentage;
	    char grade;

	    void acceptData(Scanner sc) {
	        System.out.print("Enter Student Id: ");
	        studId = sc.nextInt();
	        sc.nextLine();

	        System.out.print("Enter Name: ");
	        name = sc.nextLine();

	        System.out.print("Enter marks M1: ");
	        m1 = sc.nextInt();

	        System.out.print("Enter marks M2: ");
	        m2 = sc.nextInt();

	        System.out.print("Enter marks M3: ");
	        m3 = sc.nextInt();
	    }
	    void calculate() {
	        total = m1 + m2 + m3;
	        percentage = total / 3.0;

	        if (percentage >= 75)
	            grade = 'A';
	        else if (percentage >= 60)
	            grade = 'B';
	        else if (percentage >= 50)
	            grade = 'C';
	        else
	            grade = 'F';
	    }

	    // Display data
	    void displayData() {
	        System.out.println("\nStudent Details:");
	        System.out.println("____________");
	        System.out.println("Student Id: " + studId);
	        System.out.println("Name: " + name);
	        System.out.println("M1 : " + m1);
	        System.out.println("M2 : " + m2);
	        System.out.println("M3 : " + m3);
	        System.out.println("Total: " + total);
	        System.out.println("Percentage: " + percentage);
	        System.out.println("Grade: " + grade);
	    }
	}

	public class StudentTest {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        Student s1 = new Student();
	        Student s2 = new Student();

	        System.out.println("Enter details for Student 1:");
	        s1.acceptData(sc);
	        s1.calculate();

	        System.out.println("\nEnter details for Student 2:");
	        s2.acceptData(sc);
	        s2.calculate();

	        // Display
	        s1.displayData();
	        s2.displayData();

	        sc.close();
	}
}