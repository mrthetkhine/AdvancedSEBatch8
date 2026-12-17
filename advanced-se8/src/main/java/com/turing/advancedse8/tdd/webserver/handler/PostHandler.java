package com.turing.advancedse8.tdd.webserver.handler;

import com.turing.advancedse8.tdd.webserver.HttpRequest;
import com.turing.advancedse8.tdd.webserver.HttpResponse;
import com.turing.advancedse8.tdd.webserver.handler.action.ServerAction;

public class PostHandler extends HttpRequestHandler {

	@Override
	public void handle(HttpRequest request, HttpResponse response) {
		
		String actionUrl = request.getUrl().replace("/", ".");
		String className= "com.turing.advancedse8.tdd.webserver.handler.action"+actionUrl;
		try {
			Class clazz = Class.forName(className);
			ServerAction action = (ServerAction) clazz.newInstance();
			action.handle(request, response);
		} catch (Exception e) {
			response.setStatusCode(500);
			response.setStatusCodeDescription("Internal Error");
			
			response.addHeader("Content-Type", "text/html");
			response.setBody("<h1>Internal server error</h1>");
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
