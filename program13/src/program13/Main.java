package program13;

public class Main {

	public static void main(String[] args) {
		int limit = 10;
		for(int i=1; i<=limit;i++) {
			if(i % 2 != 0) {
				continue;
			}
			System.out.println(i);
		}
		// TODO Auto-generated method stub

	}

}
