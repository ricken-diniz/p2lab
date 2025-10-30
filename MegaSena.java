import java.util.Random;
import java.util.Arrays;
import java.util.Scanner;
import java.util.HashSet;

public class MegaSena {

	public static void main(String[] args) {
        Random random = new Random();
        Scanner sc = new Scanner(System.in);
        
        int players = sc.nextInt();
        
        for (int i = 1; i <= players; i++) {
        	
        	System.out.println("Player "+i+":");
        	for (int j = 0; j < 10; j++) {
        		
        		int[] aposta = new int[6];
        		HashSet<Integer> nums = new HashSet<>();
        		for (int k = 0; k < 6; k++) {
        			int x = random.nextInt(60) + 1;
        			
        			if (!nums.contains(x)) {
        				aposta[k] = x;
        				nums.add(x);
        				
        			} else k--;
        			
        			
        		}
        		
        		Arrays.sort(aposta);
        		
        		for (int num : aposta) {
        			
        			System.out.printf("%02d ", num);
        			
        		} System.out.println();
        		
        	}
        	
        	System.out.println();
        }
		
		
	}
	
}
