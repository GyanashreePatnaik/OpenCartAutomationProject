package reffer;

import java.util.Date;

public class emailgenerate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Date date = new Date();
		String dateString = date.toString();
		String nospaceString = dateString.replaceAll("\\s", "");
		String nospaceAndnocolonString = nospaceString.replaceAll("\\:", "");
		String emailString = nospaceAndnocolonString + "@gmail.com";
		System.out.println(emailString);
	}

}
