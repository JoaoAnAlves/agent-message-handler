package com.tecnicamente.modelmessage;

public class MessageHandler {

	private String type;
	private String message;
	
	public MessageHandler() {}
	
	public MessageHandler( String type, String message ) {
		this.type = type;
		this.message = message;
	}
	
	public String getType() {return this.type; }
	public void setType( String type ) { this.type = type; }
	
	public String getMessage() {return this.message; }
	public void setMessage( String message ) { this.message = message; }
	
	@Override
	public String toString() {
		StringBuilder message = new StringBuilder();
		
		message.append( "MessageHandler: {" );
		message.append( "\n\ttype: " ).append( ( this.type == null ? "" : this.type ) );
		message.append( "\n\tmessage: " ).append( ( this.message == null ? "" : this.message ) );
		message.append( "\n}" );
		
		return message.toString();
	}
}
