package exceptionhandling;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class CheckedException {
	public static void main(String[] args) {
		
		try {
		readfile();	
		}
		catch(Exception e) {
			System.out.println("Exception occured..File not found");
			e.printStackTrace();
		}

}
	private static void readfile() throws Exception {
		FileReader f = new FileReader("student.txt");
	}
}