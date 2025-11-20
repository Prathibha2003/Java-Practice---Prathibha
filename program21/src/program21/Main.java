package program21;

public class Main {

	public static void main(String[] args) {
		for(int i=1; i<=5; i++)
		{
			for(int j=1; j<=10-i+1; j++) // or (for int j=10;j>=i; j--)
			{
				System.out.print(j);
			}
			System.out.println();
		}
		// TODO Auto-generated method stub

	}

}
