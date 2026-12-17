package com.turing.advancedse8.tdd.webserver.handler;

import java.util.HashMap;

public class ContentTypeResolver {
	
	HashMap<String,String> contentType = new HashMap<>();
	
	ContentTypeResolver()
	{
		this.contentType.put("html", "text/html");
		this.contentType.put("htm", "text/html");
		this.contentType.put("css", "text/css");
		this.contentType.put("json", "application/json");
	}
	String resolveContentType(String fileName)
	{
		String ext = fileName.substring( fileName.lastIndexOf(".")+1);
		String contentType = this.contentType.get(ext);
		
		if(contentType==null)
		{
			contentType="text/html";
		}
		return contentType;
	}
}
