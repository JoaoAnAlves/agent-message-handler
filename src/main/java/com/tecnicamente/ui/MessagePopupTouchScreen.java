package com.tecnicamente.ui;

import java.awt.*;

import javax.swing.*;

import com.tecnicamente.modelmessage.MessageHandler;

public class MessagePopupTouchScreen {

	public static void show( MessageHandler message ) {
		SwingUtilities.invokeLater( () -> {
				
				Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
				int width = ( int ) ( screenSize.width * 0.6 );
				int height = ( int ) ( screenSize.height * 0.6 );
				
				JFrame frame = new JFrame();
				frame.setUndecorated( true );
				frame.setSize( width, height );
				frame.setLocationRelativeTo( null );
				frame.setAlwaysOnTop( true );
				
				Color bgColor;
				Color bgType;
				switch ( message.getType().toUpperCase() ) {
				case "ERROR":
				case "ERRO":
					bgColor = new Color( 139, 0, 0 );
					bgType = Color.WHITE; break;
				default:
					bgColor = new Color( 209, 223, 246 );
					bgType = Color.BLACK; break;
				}
				
				frame.getContentPane().setBackground( bgColor );
				frame.setLayout( new BorderLayout( 20, 20 ) );
				
				JLabel typeLabel = new JLabel( message.getType(), SwingConstants.CENTER );
				typeLabel.setFont( new Font( "Arial", Font.BOLD, 48 ) );
				typeLabel.setForeground( bgType );
				
				JTextArea messageArea = new JTextArea( message.getMessage() );
				messageArea.setEditable( false );
				messageArea.setWrapStyleWord( true );
				messageArea.setLineWrap( true );
				messageArea.setOpaque( false );
				messageArea.setForeground( Color.BLACK );
				messageArea.setFont( new Font( "Arial", Font.PLAIN, 36 ) );
				messageArea.setFocusable( false );
				
				JButton okButton = new JButton( "OK" );
				okButton.setFont( new Font( "Arial", Font.BOLD, 36 ) );
				okButton.setPreferredSize( new Dimension( 200, 100 ) );
				okButton.addActionListener( e -> frame.dispose() );
				
				JPanel buttonPanel = new JPanel();
				buttonPanel.setOpaque( false );
				buttonPanel.setLayout( new FlowLayout( FlowLayout.CENTER, 40, 20 ) );
				
				buttonPanel.add( okButton );
				
				frame.add( typeLabel, BorderLayout.NORTH );
				frame.add( new JScrollPane( messageArea ), BorderLayout.CENTER );
				frame.add( buttonPanel, BorderLayout.SOUTH );
				
				frame.setVisible( true );
			} 
		);
	}
}
