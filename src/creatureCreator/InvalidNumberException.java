package creatureCreator;

public class InvalidNumberException extends IllegalArgumentException  {
	public InvalidNumberException(String fieldName) {
        super(fieldName + " must be a positive number.");
    }
}
