package creatureCreator;

public class InvalidTextException extends IllegalArgumentException{
	  public InvalidTextException(String fieldName) {
	        super(fieldName + " may only contain letters, spaces, and hyphens.");
	   }
}
