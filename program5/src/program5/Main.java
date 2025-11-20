package program5;

public class Main {

	public static void main(String[] args) {
		int sumodd = 0;
		int sumeven = 0;
		for (int i=0;i<=10;i++) {
			if (i % 2 != 0) {
				sumodd += i;
			}else{
				sumeven += i;
			}
		}
		System.out.println("sum of odd numbers is: " + sumodd);
		System.out.println("sum of even numbers is:" + sumeven);
		System.out.println("total sum of odd and even:" + sumodd + sumeven);
		// TODO Auto-generated method stub

	}

}
