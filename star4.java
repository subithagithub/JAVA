package practice;
import java.util.Scanner;
public class star4 {
	public static void main(String[]args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter the num");
		int x= scanner.nextInt();
		
		for (int i=1;i<=x;i++) {
			for (int j=i;j<x;j++) {
			System.out.print(j+" ");
			
		}
		for(int j=1;j<=i;j++) {
		System.out.print("* ");
		
	}
	    System.out.println();

}
}
	}