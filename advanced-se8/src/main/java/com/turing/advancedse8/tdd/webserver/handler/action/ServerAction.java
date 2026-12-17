package com.turing.advancedse8.tdd.webserver.handler.action;

import com.turing.advancedse8.tdd.webserver.HttpResponse;
import com.turing.advancedse8.tdd.webserver.handler.HttpRequestHandler;

public abstract class ServerAction extends HttpRequestHandler{
	
	StringBuffer body=new StringBuffer();
	
	void writeBody(String str)
	{
		this.body.append(str);
	}
	void writeToResponse(HttpResponse response)
	{
		response.setHttpVersion("HTTP/1.1");
		
		response.setStatusCode(200);
		response.setStatusCodeDescription("OK");
		
	
		response.addHeader("Content-Type", "text/html");
		response.setBody(this.body.toString());
	}
}
