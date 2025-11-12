package practice;

public class demo2 {
	static int age;
	static int count=0;
	staticBlock() {
		count++;
	}
	static {
		System.out.println("static block 1");
	}
	static {
		age=23;
		System.out.println("static block 2");
	}
	public static void main(String[]args) {
		System.out.println("main method");
		
	}
	static {
		System.out.println("static block 3");
	}

}
