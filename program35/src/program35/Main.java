package program35;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter 4 numbers:");
		int a[]=new int[4];
		int n=a.length;
		for(int i=0;i<n;i++) {
			a[i]=scan.nextInt();
		}
		for(int i=0;i<n;i++) {
			System.out.print(a[i]+" ");
		}
		// TODO Auto-generated method stub

	}

}
