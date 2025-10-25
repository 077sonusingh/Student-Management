package com.nit.HashMap_Collection;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StudentDataManagement {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		HashMap<String,Integer> student = new HashMap<>();
		System.out.println("------ Student Management Menu ------");
		System.out.println("1. Add Student\r\n"
				+ "2. Update Marks\r\n"
				+ "3. Delete Student\r\n"
				+ "4. Search Student\r\n"
				+ "5. Display All Students\r\n"
				+ "6. Show Topper\r\n"
				+ "7. Show Lowest Scorer\r\n"
				+ "8. Show Total and Average Marks\r\n"
				+ "9. Exit");
		int choice;
		String name;
		do {
			System.out.println("enter the choice:");
			choice = Integer.parseInt(sc.nextLine());
		switch(choice) {
		case 1:
			System.out.println("enter the student name:");
			name = sc.nextLine();
			
			System.out.println("enter the student marks:");
		    int marks = Integer.parseInt(sc.nextLine());
			student.put(name, marks);
			
			System.out.println("student detail added succesfully");
			break;
			
		case 2:
			System.out.println("entert student name to update to the marks:");
			name = sc.nextLine();
			
			System.out.println("enter the new marks:");
			int newmarks = Integer.parseInt(sc.nextLine());
			
			student.put(name, newmarks);
			System.out.println("updated successfully...");
			break;
			
		case 3:
			System.out.println("enter the student name to delete:");
			name = sc.nextLine();
			student.remove(name);
			System.out.println("deleted successfully");
			break;
			
		case 4:
			System.out.println("enter student name to search:");
			name = sc.nextLine();
			System.out.println(name+" scored is:"+student.get(name));
			System.out.println("student name search successfully..");
			break;
			
		case 5:
			System.out.println("---- Student Records ----");
			for(Map.Entry<String, Integer> entry : student.entrySet()) {
				System.out.println(entry.getKey()+":"+entry.getValue());
			}
			break;
			
		case 6:
			
			String topperName = null;
			int max = Integer.MIN_VALUE;
			
			for(Map.Entry<String, Integer> entry : student.entrySet()) {
				if(entry.getValue()>max) {
					max = entry.getValue();
					topperName = entry.getKey();
				}
				
				
			}
			System.out.println("topper student is:"+topperName);
            
			break;
			
		case 7:
			String lowName = null;
			int min = Integer.MAX_VALUE;
			
			for(Map.Entry<String, Integer> entry : student.entrySet()) {
				if(entry.getValue()<min) {
					min = entry.getValue();
					lowName = entry.getKey();
				}
				
				
			}
			System.out.println("topper student is:"+lowName);
			break;
			
		case 8:
			int total = 0;
			for(int val:student.values()) {
				total+=val;
			}
			System.out.println("low marks student is:" + total);
			
			double avg = total/student.size();
			System.out.println("average is:"+avg);
			break;
			
		case 9:
			System.out.println("Exiting -- Thank you?");
			break;
			
			default:System.out.println("Invalid choice, enter the valid choice..");
		}
			
		}while(choice!=9);
		
		sc.close();
	}

}
