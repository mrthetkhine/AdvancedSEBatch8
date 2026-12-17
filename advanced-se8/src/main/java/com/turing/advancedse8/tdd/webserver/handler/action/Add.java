package com.turing.advancedse8.tdd.webserver.handler.action;

import com.turing.advancedse8.tdd.webserver.HttpRequest;
import com.turing.advancedse8.tdd.webserver.HttpResponse;

public class Add extends ServerAction
{
	public void handle(HttpRequest request, HttpResponse response) 
	{
		Integer a = Integer.parseInt(request.getFormVariable("a"));
		Integer b = Integer.parseInt(request.getFormVariable("b"));
		
		this.writeBody("<html>"+a+" + "+b+" is "+(a+b)+"</html>");
		
		this.writeToResponse(response);
	}
}