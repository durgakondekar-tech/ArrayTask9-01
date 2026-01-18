package TASK;
import java.util.Scanner;
public class EmployeePerformanceRating {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		//read score
		int score = sc.nextInt();
		
		
		//check performance rating
		if(score >= 75) {
			System.out.println("PERFORMANCE IS EXCELLENT");
		}else if(score >= 50) {
			System.out.println("PERFORMANCE IS GOOD");
		}else {
			System.out.println("EMPLOYEE NEED IMPROVEMENT");
		}
		sc.close();
	}
}
