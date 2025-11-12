package practice;

import java.util.Scanner;
public class loop 
{
public static void main(String[] args) 
{
	Scanner sc = new Scanner(System.in);
	int oddcount = 0;
	int evencount = 0;
	
	int num = sc.nextInt();
	for(int i = 0; i <= num; i++) 
	{
	if(i%2 == 0) 
	{
		evencount++;
	}
	else {
		oddcount++;
}
	}
	System.out.println( oddcount);
    System.out.println( evencount);
	
}
}

