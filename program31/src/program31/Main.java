package program31;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("enter n no:");
		int num = scan.nextInt();
		int count=0;
		for (int i=1; i<=num; i++) {
			if (num % i==0) {
				count++;
			}
		}
		if(count==2) {
			System.out.println("prime");
		}
		else {
			System.out.println("not prime");
		}
		// TODO Auto-generated method stub

	}

}
