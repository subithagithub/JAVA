package practice;

import java.util.Scanner;

public class star6 {

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter number of rows: ");
	        int x = sc.nextInt();
            int num=1;
	        for (int i = 1; i <= x; i++) {
	            for (int j=1; j <=x-i; j++) {
	                System.out.print(num%2+" ");
	                num ++;
	            }
	            for (int k =1; k <= i; k++) {
	                System.out.print("* ");
	            }
	            System.out.println();
	        }

	       
	    }
	}


//Enter number of rows: 5
//1 0 1 0 * 
//1 0 1 * * 
//0 1 * * * 
//0 * * * * 
//* * * * *