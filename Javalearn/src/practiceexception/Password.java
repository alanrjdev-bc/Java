package practiceexception;

import java.util.Scanner;
 
public class Password { 
	public static void main(String[] args) {
		String password="12223";
			Scanner sc=new Scanner (System.in);
			int i=1;
			do {
			System.out.println("Enter the Password : ");
			String pass1=sc.next();
			i++;
			try {
				if(pass1.equals(password)) {
					System.out.println("Correct");
					break;
				}
				else if (i>3) {
					throw new MaxAttemptsExceededException();
					}
				}    
				catch(MaxAttemptsExceededException des) {
					System.out.println(des.getMessage());
				}
			
			}while(i<=3);
			
			
		   
			
	}
		
	}


