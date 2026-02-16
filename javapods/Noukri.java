package com.javapods;

import java.util.Scanner;

public class Noukri {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your Name : ");
		String name = sc.next();
		
		System.out.print("Enter your PhoneNumber : ");
		long phone = sc.nextLong();
		
		System.out.println("Enter your age : ");
		int age = sc.nextInt();
		
		if(age <= 23 && age>19) {
			System.out.print("Are you a Student : ");
			String exp = sc.next();
		}else if(age > 23) {
			System.out.print("Did you worked before. Y/N :  ");
			char workstatus = sc.next().charAt(0);
			if(workstatus == 'Y') {
				System.out.print("Please enter your experience : ");
				int Workexp = sc.nextInt();
				if(Workexp <= 4 ) {
					System.out.println("We will find you job Based on the requirements");
				}else if(Workexp > 4) {
					System.out.println("How many companies did you worked before : ");
					int companies = sc.nextInt();
					if(companies < 2) {
						System.out.println("We will give you our response soon with 5% bonus");
					}else if(companies > 5) {
						System.out.println("Good! We will give you our response with 10% bonus");
					}else {
						System.out.println("Good! We will give you our response with 20% bonus");
					}
				}
				else {
					System.out.println("Incorrect Data");
				}
			}else if(workstatus == 'N') {
				
			}
			else {
				System.out.println("Incorrect Data");
			}
		}
		
		
		
		
	}

}
