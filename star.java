package practice;
import java.util.Scanner;
public class star {
	public static void main(String[]args) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter the num");
		int x= scanner.nextInt();
		
		for (int i=x;i>=1;i--) {
			for (int j=i;j>=1;j--) {
			System.out.print(i+ " ");
			
		}
		System.out.println();
		
	}

}
}

