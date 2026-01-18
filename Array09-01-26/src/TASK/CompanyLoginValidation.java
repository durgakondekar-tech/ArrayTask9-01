package TASK;
import java.util.Scanner;
public class CompanyLoginValidation {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int Password = 1234;
		boolean isLoggedIn = false;
		
		//maximum 3 inputs
		for(int i=1 ; i<=3; i++) {
			int enteredPassword = sc.nextInt();
			
			if(enteredPassword == Password) {
				System.out.println("LOGIN SUCCESSFULL");
				isLoggedIn = true;
				break;
			}
		}
		
		//if attempts is fail
		if(!isLoggedIn) {
			System.out.println("ACCOUNT LOCKED");
		}
		
		sc.close();
		
	}
}
