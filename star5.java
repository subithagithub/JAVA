package pattern;

import java.util.Scanner;

public class four {

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter number of rows: ");
	        int x = sc.nextInt();

	        for (int i = 1; i <= x; i++) {
	            for (int j= 1; j <=x-i; j++) {
	                System.out.print(j+" ");
	            }
	            for (int k =1; k <= i; k++) {
	                System.out.print("* ");
	            }
	            System.out.println();
	        }

	       
	    }
	}


//Enter number of rows: 5
//1 2 3 4 * 
//1 2 3 * * 
//1 2 * * * 
//1 * * * * 
//* * * * *