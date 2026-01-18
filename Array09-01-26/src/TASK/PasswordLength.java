package TASK;
import java.util.Scanner;
public class PasswordLength {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		//read number
		int len = sc.nextInt();
		
		
		//check the length of password
		if(len >= 8) {
			System.out.println("PASSWORD IS STRONG");
		}
		else {
			System.out.println("PASSWORD IS WEAK");
		}
		sc.close();
	}
}
