
package practice;
import java.util.Scanner;
public class employee {


int age;
	String name;
	float salary;
	String designation;
	String companyName;
	String doj;
	Employee1(int age, String name) {
		this.age=age;
		this.name=name;
	}
	Employee1(float salary, String designation) {
		this.salary=salary;
		this.designation=designation;
	}
	Employee1(String name) {
		this.name=name;
	}
	
public Employee1(int age, String name, float salary, String designation, String companyName) {
	this.age=age;
	this.name=name;
	this.salary=salary;
	this.designation=designation;
	this.companyName=companyName;
}
public Employee1(String name,String companyName, float salary,int age, String designation) {
	this.age=age;
	this.name=name;
	this.salary=salary;
	this.designation=designation;
	this.companyName=companyName;
}

public static void main(String[] args) {
	Employee1 e1=new Employee1("keerthi");
	System.out.println(e1.age);
	System.out.println(e1.name);
	System.out.println("-----------------");
	
	Employee1 e2=new Employee1(32, "Ashwath");
	System.out.println(e2.age);
	System.out.println(e2.name);
	System.out.println("-----------------");
	
	Employee1 e3=new Employee1(25,"Sara",250000,"Product Manager","Infosys");
	System.out.println(e3.age);
	System.out.println(e3.name);
	System.out.println(e3.salary);
	System.out.println(e3.designation);
	System.out.println(e3.companyName);
	
}
}