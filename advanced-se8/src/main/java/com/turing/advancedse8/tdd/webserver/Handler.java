package com.turing.advancedse8.tdd.webserver;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class Handler {
	HttpRequestParser requestParser =new HttpRequestParser();
	ResponseHandler handler = new ResponseHandler();
	ResponseWriter writer = new ResponseWriter();
	
	
	public void run(InputStream in, OutputStream out)
	{
		try {
			HttpRequest request = this.requestParser.parse(in);
			HttpResponse response = this.handler.handle(request);
			
			System.out.println("Response "+response);
			this.writer.write(response, out);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
