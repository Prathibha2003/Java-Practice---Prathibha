package program12;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter n number:");
		int n = scan.nextInt();
		int sum = 0;
		int i = 1;
		while (i<=n) {
			if(i % 4 == 0) {
				i++;
				continue;
			}
			
			sum += i * i;
			i++;
		}
		System.out.println("Sum of squares:" + sum);
	}

}
