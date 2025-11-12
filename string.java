package practice;
import java.util.scanner;

public class string {
public static void main(String[] args) {
	string x="helloworld";
	int sum=0;
	for(char c:x.tocharArray()) {
		if(c>'0' && c<='9')
		sum=sum+c-0;
	}
	
	System.out.println(sum);
	//System.out.println(x.toLowercase);
	//System.out.println(c);
}
}
