package program17;

public class Main {

	public static void main(String[] args) {
		outer:for (int i=1; i<=3; i++) {
			inner:for (int j=1; j<=4;j++) {
				if(i==2) {
				break outer;
			}
			System.out.println("i:"+ i+ "j:" + j);
		}
		// TODO Auto-generated method stub

		}
	}
}


