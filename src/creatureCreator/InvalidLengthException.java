package creatureCreator;

public class InvalidLengthException extends IllegalArgumentException  {
	 public InvalidLengthException(String fieldName, int minLength) {
	        super(fieldName + " must contain at least " + minLength + " characters.");
	 }
}
