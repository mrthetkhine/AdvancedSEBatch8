package com.turing.advancedse8.tdd.webserver.handler.action;

import java.util.Date;
import com.turing.advancedse8.tdd.webserver.HttpRequest;
import com.turing.advancedse8.tdd.webserver.HttpResponse;

public class Now extends ServerAction
{
	public void handle(HttpRequest request, HttpResponse response) 
	{
		System.out.println("server action Now executed");
		this.writeBody("<html>"+new Date()+"</html>");
		this.writeToResponse(response);
	}
}