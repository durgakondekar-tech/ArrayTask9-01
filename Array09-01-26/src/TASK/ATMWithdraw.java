package TASK;
import java.util.Scanner;
public class ATMWithdraw {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		//read amount
		int bal = sc.nextInt();
		int amt = sc.nextInt();
		
		//check withdraw condition
		if(amt % 100 != 0) {
			System.out.println("AMOUNT IS INVALID");
		}
		else if(bal < amt) {
			System.out.println("INSUFFICIENT BALANCE");
		}
		else {
			System.out.println("WITHDRAW SUCCESSFUL");
		}
		sc.close();
	}

}
