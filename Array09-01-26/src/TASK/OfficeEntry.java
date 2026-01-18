package TASK;
import java.util.Scanner;
public class OfficeEntry {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		//check entry time of employee
		int time = sc.nextInt();
		
		//check eligibility 
		
		if(time <= 9) {
			System.out.println("ALLOWED");
		}
		else 
		{
			System.out.println("LATE ENTRY");
		}
		sc.close();
	}

}
