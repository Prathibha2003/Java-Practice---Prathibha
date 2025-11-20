package program32;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter n number:");
		int n = scan.nextInt();
		
		findPrime(n);
		// TODO Auto-generated method stub

	}
 static void findPrime(int n ) {
		int count=0;
		for (int i=1; i<=n; i++) {
			if(n % i==0) {
				count++;
			}
		}
		if(count==2) {
			System.out.println("prime");
		}
		else {
			System.out.println("not prime");
		}
	}

}
