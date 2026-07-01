package za.co.ordermanagement.exception;

public class OrderException extends RuntimeException {
	private String message;
	public OrderException() {}
	public OrderException(String message) {
		super(message);
		this.message = message;
	}

}
