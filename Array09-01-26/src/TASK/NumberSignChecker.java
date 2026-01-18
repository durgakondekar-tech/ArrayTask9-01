package TASK;
import java.util.Scanner;
public class NumberSignChecker {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		//read number
		int n = sc.nextInt();
		
		//check the sign of number
		if(n > 0) {
			System.out.println("NUMBER IS POSITIVE NUMBER");
		} 
		else if(n < 0) {
			System.out.println("NUMBER IS NEGATIVE NUMBER");
		}
		else {
			System.out.println("NUMBER IS ZERO");
		}
		
		sc.close();
	}

}
