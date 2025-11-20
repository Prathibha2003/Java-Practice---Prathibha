package program1;

public class Main {
	public static int totalCost(int costperitem, int noofitems) {
		int totalamount= costperitem * noofitems;
		
		return totalamount;
		
		
	}

	public static void main(String[] args) {
		int costpeitem=60;
		int noofitms=6;
		int totalamount=totalCost(costpeitem,noofitms);
		System.out.println("the total amount is:" + totalamount);

	}

}
