package program3;
import java.util.Scanner;


public class Main {

	
	public static void main(String[] args) {
		Scanner scan =new Scanner(System.in);
		System.out.println("enter a number:");
		int n = scan.nextInt();
		numberIs(n);
		
		// TODO Auto-generated method stub

	}
	static void numberIs(int value) {
		if (value % 2 == 0) {
			System.out.println("positive");
		}
		else {
			System.out.println("negative");
		}
	}

}
