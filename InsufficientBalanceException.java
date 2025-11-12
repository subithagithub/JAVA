package pratice;

public class insufficienbalanceexception extends RuntimeException{
	private String message ;
	Insufficienbalanceexception(String message) {
		super(message);
		
		this.message=message;
	}
	public String getmessage()  {
		return message;
	}
	
	
	
}