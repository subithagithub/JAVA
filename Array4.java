package practice;
import java.util.Scanner;
public class Array4 {
		public static void main(String[] args) {
			Scanner sc= new Scanner(System.in);
			int[] arr= {20,50,40,80,90};
			System.out.println("Enter new element: ");
			int newelement=sc.nextInt();
			System.out.println("Enter Position");
			int pos =sc.nextInt();
			int[] resultarray = deleteelement(pos,newelement,arr);
			//System.out.println(Arrays.toString(resultarray));
			for(int i=0;i<resultarray.length;i++) {
				System.out.println(resultarray[i]);
			}
		}
		
		private static int[] deleteelement(int pos, int newelement, int[] arr ) {
			int[] newarray = new int[arr.length-1];
			pos=pos-1;
			newarray[pos]=newelement;
			
			for(int i=0;i<newarray.length;i++) { // to get the old array values
				if(i<pos) {
					newarray[i]=arr[i];
				}
				else {
	                newarray[i+1] = arr[i+1];         
	            }
			}
			return newarray;
		}
		

	}