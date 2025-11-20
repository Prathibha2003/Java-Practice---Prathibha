package program7;

public class Main {

	public static void main(String[] args) {
		int sumeven = 0;
		int sumodd = 0;
		int i = 1;
		do {
			if (i % 2 == 0){
				sumeven += i;
				
			}
			else {
				sumodd += i;
			}
			i++;
		}while (i<=20);
		System.out.println("even:" + sumeven);
		System.out.println("odd: "+ sumodd);
		// TODO Auto-generated method stub

	}

}
