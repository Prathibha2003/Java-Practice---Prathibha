package program26;

public class Main {

	public static void main(String[] args) {
		for (int i= 1; i<= 5; i++) {
			for(int j=1; j<=5-i+1;j++) {
				System.out.print(" ");
			}
			for(int k=1; k<=i;k++) {
				System.out.print("* ");
			}
			System.out.println();
		}
			for(int i=1; i<= 5; i++) {
			for(int l=1; l<=i;l++) {
				System.out.print(" ");
			}
			for(int m=1; m<=4-i+1;m++) {
				System.out.print(" *");
			}
			System.out.println();
			
		}
		// TODO Auto-generated method stub

	}

}

