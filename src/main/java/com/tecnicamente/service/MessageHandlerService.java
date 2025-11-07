package com.tecnicamente.service;

import com.tecnicamente.modelmessage.MessageHandler;
import com.tecnicamente.ui.MessagePopup;
import com.tecnicamente.ui.MessagePopupTouchScreen;

import jakarta.enterprise.context.ApplicationScoped;
//import javax.enterprise.context.ApplicationScoped;


@ApplicationScoped
public class MessageHandlerService {
	
	public void handleError( MessageHandler message ) {
		
		System.out.println( "[MESSAGE RECEIVED] " + message );
//		MessagePopup.show( message );
		MessagePopupTouchScreen.show( message );
	}
}
