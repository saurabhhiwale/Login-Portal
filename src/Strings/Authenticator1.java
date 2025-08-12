package Strings;

import java.util.Scanner;

public class Authenticator1 {
	
	static Scanner sc=new Scanner(System.in);
	
	public static String set_username;
	public static String set_password;
	public static char choice;
	public static String username;
	public static String password;
	
	public static void setCredentials() {
		
		System.out.println();
		System.out.println("Welcome On My Login Portal !!");
		System.out.println("---------------------------");

			System.out.println("Set Username: ");
			set_username=sc.next();
			
			if(set_username.contains("@") && set_username.contains(".")) {
				System.out.println("Set Password: ");
				set_password=sc.next();
			
			}
			else {
				System.out.println("Username Must be a Gmail!!");
				 System.exit(0);
			}
		
	}
	
	
	public static void getCredential() {
		setCredentials();
		
		do{System.out.println("Enter y to proceed and n for exit!!");
		choice=sc.next().toLowerCase().charAt(0);
		}
		while(choice !='y' && choice !='n');		
		
		
		if(choice=='y') {
			System.out.println("Enter Username: ");
			username=sc.next();
			System.out.println("Enter Password: ");
			password=sc.next();
		}
		else {
			System.out.println("Thank you.. Have a nice day!!");
			System.exit(0);
		}

	}
	
	public static void checkCredential() {
		getCredential();
		if(set_username.equals(username)) {
			if(set_password.equals(password)) {
				System.out.println("Login Successful...");
			}
			else {
				System.out.println("Invalid Password!!");
				System.exit(0);
			}
		}
		else {
			System.out.println("Invalid Username!!");
			System.exit(0);
		}
	}
	
	public static void main(String[] args) {
		  
		checkCredential();
	}

}
