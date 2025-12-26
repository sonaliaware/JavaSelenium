package revision;

import java.util.InputMismatchException;

public class ThrowKey {

	public static void main(String[] args) 
	{
		// Throw keyword is useful to throw exception
		//Throws keyword is declared Exception
		if("Hello World" ==null)
		{
			throw new NullPointerException();
		}
		
		else
		{
			throw new InputMismatchException();
		}
			
	}

}
