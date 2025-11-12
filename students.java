package practice;
public class Students {
  static int age=21;
  public static void study(){
    System.out.println("Student is studying");
   
  }
 
     
  }
  public class test{
	  Students.study();
	     System.out.println(Students.age);
	     System.out.println("..........");
	     study();
	     System.out.println("........");
	     Students s=new Student();
	     s.study();
	     System.out.println(s.age);
  }
  
}
