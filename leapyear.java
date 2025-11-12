package practice;
import java.util.Scanner;
public class leapyear {
  public static void main(String[] args) {
	  
  
  Scanner sc=new Scanner(System.in);
  System.out.println("enter date");
  int date=sc.nextInt();
  System.out.println("enter month");
  int month=sc.nextInt();
  System.out.println("enter year");
  int year=sc.nextInt();
  if(date>0 && date<=31 && month>0 && month<=12 && year>0 )
  {
	  if(date<=31 && month==1 ||month==3 ||month==5 ||month==7 ||month==9||month==12)
      System.out.println("valid");
  }
  else if(date<=30 && month==4||month==6||month==8||month==10||month==11)
  {
	  System.out.println("valid");
  }
  else if(date==29 && month==2)
  {
		  if(year%4==0 && year%100!=0||year%400==0) {
			  System.out.println("valid .. leap year");
		  }
		  else {
			  System.out.println("Invalid");
		  }
	  }
	  else {
		  System.out.println("valid");
	  }
	  
	  }
  else {
	  System.out.println("invalid");
  }
  sc.close();
  }
}
 