package practice;
import java.util.Scanner;
public class array {
	public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
	int arrsize=sc.nextInt();
	
	int[]arr=new int[arrsize];
	for(int i=0;i<arrsize;i++) {
		arr[i]=sc.nextInt();
	}
	for(int i=0;i<arrsize;i++) {
		System.out.println(arr[i]);
	}
	}

}
