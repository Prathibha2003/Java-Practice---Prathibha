package program30;

public class Main {

	public static void main(String[] args) {
		int num=123456789;
		int rev=0;
		while(num!=0) {
			int rem=num % 10;
			if(rem==0) {
				System.out.println(rem);
				
			}
			rev=rev*10 +rem;
			num /=10;
		}
		// TODO Auto-generated method stub

	}

}
