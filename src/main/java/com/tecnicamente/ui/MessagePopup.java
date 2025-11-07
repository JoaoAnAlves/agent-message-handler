package com.tecnicamente.ui;

import javax.swing.*;
import java.awt.*;

import com.tecnicamente.modelmessage.MessageHandler;

public class MessagePopup {

	public static void show( MessageHandler message ) {
		
		SwingUtilities.invokeLater( () -> {
				
				JFrame frame = new JFrame( "Message Notification" );
				frame.setDefaultCloseOperation( JFrame.DISPOSE_ON_CLOSE );
	            frame.setSize( 400, 180 );
	            frame.setLayout( new BorderLayout() );
	            frame.setAlwaysOnTop( true );
//	            frame.setUndecorated( true );
	            
	            JLabel typeLabel = new JLabel( "Type: " + message.getType(), SwingConstants.CENTER );
	            typeLabel.setFont( new Font( "Arial", Font.BOLD, 18 ) );
	            typeLabel.setForeground( Color.RED );

	            JLabel messageLabel = new JLabel( "<html><center>" + message.getMessage() + "</center></html>", SwingConstants.CENTER );
	            messageLabel.setFont( new Font( "Arial", Font.PLAIN, 14 ) );

	            frame.add( typeLabel, BorderLayout.NORTH );
	            frame.add( messageLabel, BorderLayout.CENTER );

	            frame.setLocationRelativeTo( null );
	            frame.setVisible( true );
			} 
		);
	}
}
