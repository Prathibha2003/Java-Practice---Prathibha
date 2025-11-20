package program38;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter any String in upper case:");
		String s = scan.next();
		s=s.toLowerCase();
		int vowels=0;
		int consonants=0;
		int numbers=0;
		for(int i=0; i<=s.length()-1; i++) {
			char ch = s.charAt(i);
			if(ch == 'a' || ch=='e' || ch == 'i' || ch == 'o' || ch=='u') {
				vowels++;
			}
			else if(ch >= 'a' && ch>='z') {
				consonants++;
			}
			else if(ch>='0' && ch>='9') {
				numbers++;
			}
			else {
				
			}
		}
		// TODO Auto-generated method stub

	}

}
