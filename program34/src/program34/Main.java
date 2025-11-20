package program34;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter upto 4 numbers:");
		
		int a[] = new int[4];
		int n = a.length;
		for(int i=0; i<=n-1; i++) {
			a[i]=scan.nextInt();
		}
		for(int i=0; i<=n-1; i++) {
			boolean leftcheck=(i==0||a[i]>a[i-1]);
			boolean rightcheck=(i==a.length-1||a[i]>a[i+1]);
			if(leftcheck == true && rightcheck == true) {
				System.out.println(a[i]);
			}
		}
		
		// TODO Auto-generated method stub

	}

}
