package com.turing.advancedse8.tdd.webserver;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.turing.advancedse8.tdd.webserver.handler.RequestHandler;

public class Handler {
	HttpRequestParser requestParser =new HttpRequestParser();
	RequestHandler handler = new RequestHandler();
	ResponseWriter writer = new ResponseWriter();
	
	
	public void run(InputStream in, OutputStream out)
	{
		try {
			HttpRequest request = this.requestParser.parse(in);
			HttpResponse response = this.handler.handle(request);
			
			System.out.println("Response "+response);
			this.writer.write(response, out);
		} catch (Exception e) {
			System.out.println("Error=>> "+e.getMessage());
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
