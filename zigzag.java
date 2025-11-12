package practice;

import java.util.Scanner;
public class zigzag {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Amount");
		int amount=sc.nextInt();
		int [] moneyNotes= {2000,500,200,100,50,20,10,5,2,1};
		int[] moneycount=new int[10];
		int i=0;
		while(amount!=0) {
			moneycount[i]=amount/moneyNotes[i];
			amount=amount%moneyNotes[i];
					i++;
			}
		for(int j=0;j<moneycount.length;j++) {
			if(moneycount[j]!=0)
		
		System.out.println(moneyNotes[j]+" ==> "+moneycount[j]);   
	}
		
		
	}

}