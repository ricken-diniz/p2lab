import java.util.Scanner;

public class LargestWord {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		while(true) {
			
			String[] words = sc.nextLine().split(" ");
			
			if (words.length == 1) break;
			
			String largest = words[0];
			
			for (int i = 1; i < words.length; i++) {
				
				if (words[i].length() > largest.length()) largest = words[i];
				
			}
			
			System.out.println(largest);
		}
		
	}
	
}
