package de.redstonia.ravengard.item;

public class NotARavengardItemException extends Exception {
	private static final long serialVersionUID = 1L; // Appeasing the Serialization gods
	
	public NotARavengardItemException(String message) {
		super(message);
	}
}
