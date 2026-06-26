package com.jsp.mobilecrud;

import java.util.Scanner;

public class MobileDriver {
	public static void main (String args[]) {
		
//		System.out.print("enter your choise");
//		boolean flag = true;
//		while(flag) {
//			System.out.println("1: ")
//		}
//		
		
Scanner sc = new Scanner(System.in);
		
		boolean flag = true;
		
		while(flag) {
			System.out.println("Enter Your Choice: \n"
					+"1 INSERT Mobile: \n"
					+"2 DELETE Mobile : \n"
					+"3 UPDATE Mobile name : \n"
					+"4 FETCH all mobile : \n"+
					"5 EXIT: ");
					
			int choice = sc.nextInt();
			
			switch(choice) {
			
			case 1:{
				MobileRepo.mobileInsert();
				System.out.println("======Data Insert Successfullly======");
			}
			break;
			
			case 2:{
				MobileRepo.deleteMobile();
				System.out.println("==========Delete Successfully==========");
				
			}
			break;
			case 3:{
				MobileRepo.mobileUpdate();
				System.out.println("==========Updated Successfully========== ");
			}
			break;
			case 4:{
				MobileRepo.mobileFetch();
				System.out.println("=============Fetch Successfully=============");
			}
			break;
			case 5:{
				System.out.println("Are you sure to Exit: \n 1.Yes \n 2.No ");
				int s = sc.nextInt();
				if(s==1) {
					flag = false;
					System.out.println("Thank You");
				}else continue;
				
			}
			break;
			
			default:
				System.out.println("Invalid Selection");
			
		}
							
	}
		
		
//		MobileRepo.mobileInsert();
//		MobileRepo.mobileUpdate();
//		MobileRepo.mobileFetch();
	}
}
