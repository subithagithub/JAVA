package practice;
import java.util.Scanner;
public class diamondstar {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter row:");
        int x = sc.nextInt();
        
        for(int i = 1; i <= x; i++){            
            for(int j = 1; j <= x - i; j++){    
                System.out.print("  ");         
            }
            for(int k = 1; k <= (2*i-1); k++){        
                System.out.print("* ");
            }
            System.out.println();
        }
            for(int i = x-1; i >= 1; i--) {            
                for(int j = x; j > i; j--){    
                    System.out.print("  ");         
                }
                for(int j= 1; j <= (2*i-1); j++){        
                    System.out.print("* ");
                }
            System.out.println();
        }
	

	}
}