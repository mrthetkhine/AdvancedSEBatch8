package com.turing.advancedse8.tdd.webserver.handler.action;

import com.turing.advancedse8.tdd.webserver.HttpRequest;
import com.turing.advancedse8.tdd.webserver.HttpResponse;
import com.turing.advancedse8.tdd.webserver.handler.HttpRequestHandler;

public class HelloWorld extends ServerAction
{
	public void handle(HttpRequest request, HttpResponse response) 
	{
		System.out.println("server action Hello World executed");
		this.writeBody("<html>Hello World</html>");
		this.writeToResponse(response);
	}
}
