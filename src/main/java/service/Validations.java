package service;

public class Validations {
	public static Boolean validarPassword(String Password) {
		int specNumber = 0;
		int charNumber = 0;
		int numNumber = 0;

        if(Password == "" || Password.length() < 8) {
            return false;
        }
		
		for(int i = 0; i < Password.length(); i++) {
			if(Password.charAt(i) >= 48 && Password.charAt(i) <= 57) {
				numNumber++;
			}
			else if((Password.charAt(i) >= 65 && Password.charAt(i) <= 90) || (Password.charAt(i) >= 97 && Password.charAt(i) <= 122)) {
				charNumber++;
			}
			else if(Password.charAt(i) >= 42 && Password.charAt(i) <= 45) {
				specNumber++;
			}
		}
		
		if(charNumber == 0 || numNumber == 0 || specNumber == 0) {
			return false;
		}
		
		return true;
	}
}
