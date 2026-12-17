package com.turing.advancedse8.tdd.webserver.handler;

import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

import com.turing.advancedse8.tdd.webserver.HttpRequest;
import com.turing.advancedse8.tdd.webserver.HttpResponse;

public class GetHandler extends HttpRequestHandler {

	@Override
	public void handle(HttpRequest request, HttpResponse response) {
		String url = request.getUrl();
		
		String fileName =url;
		if(url.equals("/"))
		{
			fileName ="/index.html";
		}
		fileName = WEB_ROOT+fileName;
		try
		{
			response.setHttpVersion("HTTP/1.1");
			
			String content = Files.readString(Path.of(fileName));
			
			response.setStatusCode(200);
			response.setStatusCodeDescription("OK");
			
			String contentType = this.contentTypeResolver.resolveContentType(fileName);
			response.addHeader("Content-Type", contentType);
			response.setBody(content);
		}
		catch(NoSuchFileException notFound)
		{
			response.setStatusCode(404);
			response.setStatusCodeDescription("Not Found");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}

}
