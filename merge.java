package practice;
import java.util.Arrays;
import java.util.Scanner;
public class merge {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System .in);
		
		int []arr1= {5,15,25,35};
		int []arr2= {10,20,30,40};
		
		int merged[] = new int[arr1.length+arr2.length];
		
		for(int i=0;i< arr1.length;i++) {
			merged[i]=arr1[i];
		}
		
		for(int i=0;i<arr2.length;i++) {
			merged[arr1.length+i]=arr2[i];
		}
		System.out.println(Arrays.toString(merged));
			
		
	}

}
