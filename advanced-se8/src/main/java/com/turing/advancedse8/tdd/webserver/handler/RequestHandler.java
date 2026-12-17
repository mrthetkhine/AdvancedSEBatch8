package com.turing.advancedse8.tdd.webserver.handler;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.HashMap;

import com.turing.advancedse8.tdd.webserver.HttpRequest;
import com.turing.advancedse8.tdd.webserver.HttpResponse;

public class RequestHandler {
	public static String WEB_ROOT = "../WebRoot";
	
	ContentTypeResolver contentTypeResolver = new ContentTypeResolver();
	
	HashMap<String,HttpRequestHandler> handlers = new HashMap<>();
	HttpRequestHandler getHandler = new GetHandler(); 
	HttpRequestHandler postHandler= new PostHandler();
	
	public RequestHandler()
	{
		this.handlers.put("GET", getHandler);
		this.handlers.put("POST", postHandler);
	}
	
	HttpRequestHandler getHandler(String method)
	{
		HttpRequestHandler handler = this.handlers.get(method);
		if(handler ==null)
		{
			handler = this.getHandler;
		}
		return handler;
	}
	
	public HttpResponse handle(HttpRequest request) {
		HttpResponse response = new HttpResponse();
		
		HttpRequestHandler handler = this.getHandler(request.getHttpMethod());
		handler.handle(request, response);
		
		return response;
	}
	
	
	
}
