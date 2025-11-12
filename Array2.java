package practice;
import java.util.Scanner;
public class Array2 {
	public static void main(String[] args) {
	    Scanner sc = new Scanner(System.in);
	    int arrsize=sc.nextInt();
	    int oddsum=0;
	    int evensum=0;
	    
	    int []arr=new int[arrsize];
	    for(int i=0;i<arrsize;i++) {
	    	arr[i]=sc.nextInt();
	    	
	    }
	    for(int i=0;i<arrsize;i++)
	    	{
	    	int res=arr[i];
	    	if(res%2==0) {
	    		evensum+=res;
	    	}
	    	else
	    		oddsum+=res;
	    	
	        }
	       System.out.println(evensum);
	       System.out.println(oddsum);
	}
}

