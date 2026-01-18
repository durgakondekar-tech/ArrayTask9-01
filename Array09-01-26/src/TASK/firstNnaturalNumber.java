package TASK;
import java.util.Scanner;
public class firstNnaturalNumber {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		//read number 
		int n = sc.nextInt();
		
		//print number from 1 to n
		for(int i=1;i<=n;i++) {
			System.out.println(i + " ");
		}
		
		sc.close();
	}
}
