package temp;

import java.util.Date;

public class GenerateEmail {
	
	public static void main(String[] args) {
		
	Date date = new Date();
	String dateString = date.toString();
	String nospaceString = dateString.replaceAll("\\s", "");
	String nospaceAndnoColonString= nospaceString.replaceAll("\\:","");
	String emailwithTimeStamp = nospaceAndnoColonString + "@gmail.com";
	System.out.println(emailwithTimeStamp);
		
		
	}
	
 
 
 
 
}
