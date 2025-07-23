package webcomm;


public abstract class WSAcces {
	
	private String message;
	public WSAcces(String message) {
		this.message = message;
	}

	public String getMessage() {
		return message;
	}
        
	public void execute(String loginToken) {
	};

	public static WSAcces getInstance() {
		return null;
	};
}
