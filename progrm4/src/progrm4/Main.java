package progrm4;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		Scanner scan = new Scanner (System.in);
		System.out.println("Enter n number: ");
		int n = scan.nextInt();
		int fact = 1;
		while(n>0) {
			fact = fact * n;
			n--;
		}
		System.out.println("the factorial number is: " + fact);

	}

}
