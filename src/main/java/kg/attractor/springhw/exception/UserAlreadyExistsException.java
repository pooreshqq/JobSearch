package kg.attractor.springhw.exception;

public class UserAlreadyExistsException extends IllegalArgumentException{
    public UserAlreadyExistsException() {
        super("User already exists");
    }
}
