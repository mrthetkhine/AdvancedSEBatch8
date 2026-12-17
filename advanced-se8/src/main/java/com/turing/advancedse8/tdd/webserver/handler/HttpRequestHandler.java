package com.turing.advancedse8.tdd.webserver.handler;

import com.turing.advancedse8.tdd.webserver.HttpRequest;
import com.turing.advancedse8.tdd.webserver.HttpResponse;

public abstract class HttpRequestHandler {
public static String WEB_ROOT = "../WebRoot";
	
	ContentTypeResolver contentTypeResolver = new ContentTypeResolver();
	
	public abstract void handle(HttpRequest request,HttpResponse response);
}
