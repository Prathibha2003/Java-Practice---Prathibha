package program37;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter String:");
		String s =scan.nextLine();
		String rev="";
		for(int i=s.length()-1; i>=0; i--) {
			rev += s.charAt(i);
		}
		System.out.println("Original:" + s);
		System.out.println("Reverse:" + rev);
		if(s.equalsIgnoreCase(rev)) {
			System.out.println("It is palindrome");
		}
		else {
			System.out.println("Not palindrome");
		}
		// TODO Auto-generated method stub

	}

}
