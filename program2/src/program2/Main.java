package program2;

import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter first number:");
		int a = scan.nextInt();
		System.out.println("Enter second number:");
		int b = scan.nextInt();
		int result = getSum(a, b);
		System.out.println("the sum of two numbers is:" + result);
		// TODO Auto-generated method stub

	}
	static int getSum(int a, int b) {
		return a + b;
		
	}

}
