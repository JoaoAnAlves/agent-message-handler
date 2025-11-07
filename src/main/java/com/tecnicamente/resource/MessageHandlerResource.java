package com.tecnicamente.resource;

import com.tecnicamente.modelmessage.MessageHandler;
import com.tecnicamente.service.MessageHandlerService;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;
//import javax.inject.Inject;
//import javax.ws.rs.*;
//import javax.ws.rs.core.MediaType;
//import javax.ws.rs.core.Response;


@Path("/message")
public class MessageHandlerResource {
	
	@Inject
	MessageHandlerService messageService;
	
	@POST
	@Path( "/report" )
	@Consumes( MediaType.APPLICATION_JSON )
	@Produces( MediaType.TEXT_PLAIN )
	public Response reportMessage( MessageHandler message ) {
		
		try {
			
			messageService.handleError( message );
			return Response.ok( "Message received successfully" ).build();
			
		} catch ( Exception e ) {
			e.printStackTrace();
			return Response.status( Response.Status.INTERNAL_SERVER_ERROR )
					.entity( "Failed to process error: " + e.getMessage() )
					.build();
		}
	}

}
