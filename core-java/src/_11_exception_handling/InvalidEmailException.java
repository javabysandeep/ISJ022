package _11_exception_handling;

public class InvalidEmailException extends RuntimeException {
    public InvalidEmailException() {
        super();
    }

    public InvalidEmailException(String s) {
        super(s);
    }
}
