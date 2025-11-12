package practice;
import java.util.Scanner;
public class Array3 {
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    int[] arr= {10,20,30,40,50};
	    System.out.println("enter position");
	    int pos=sc.nextInt();
	    int[]resultarray=insertelement(pos,newelement,arr);
	}
	private static int[]insertelement(int pos,int newelement,int[]arr)
	for(int i=0;i<arr.length;i++)
	{
		if((pos-1)==i) {
			arr[i]=newelement;
			
		}
	}
	return arr;
	    		
	    
	    

}
