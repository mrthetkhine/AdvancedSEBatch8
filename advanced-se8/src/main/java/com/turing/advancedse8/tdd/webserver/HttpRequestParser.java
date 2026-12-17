package com.turing.advancedse8.tdd.webserver;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

public class HttpRequestParser {

	static String CONTENT_LENGTH  ="Content-Length";
	public HttpRequest parse(InputStream in) {
		
		HttpRequest request = new HttpRequest();
		DataInputStream dIn = new DataInputStream(in);
		
		try {
			parseStatusLine(request, dIn);
			parseHeaders(request, dIn);
			parseBody(request, dIn);
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return request;
	}
	private void parseBody(HttpRequest request, DataInputStream dIn) throws IOException {
		String contentLength = request.getHeader(CONTENT_LENGTH);
		if(contentLength !=null)
		{
			Integer length = Integer.parseInt(contentLength);
			byte[] bytes = new byte[length];
			dIn.read(bytes);
			
			String body = new String(bytes);
			request.setBody(body);
			
			parseFormVariables(request, body);
		}
	}
	private void parseFormVariables(HttpRequest request, String body) {
		String contentType = request.getHeader("Content-Type");
		if(contentType !=null && contentType.equals("application/x-www-form-urlencoded"))
		{
			String[] variables = body.split("&");
			for(String variable: variables)
			{
				String data [] = variable.split("=");
				String name = data[0];
				String value = data[1];
				request.setFormVariable(name, value);
			}
		}
	}
	private void parseStatusLine(HttpRequest request, DataInputStream dIn) throws IOException {
		String statusLine = dIn.readLine();
		String[]statusLineData = statusLine.split(" ");
		
		String httpMethod = statusLineData[0];
		request.setHttpMethod(httpMethod);
		
		String url = statusLineData[1];
		request.setUrl(url);
		
		String httpVersion = statusLineData[2];
		request.setHttpVersion(httpVersion);
	}
	private void parseHeaders(HttpRequest request, DataInputStream dIn) throws IOException {
		String line;
		while( !(line= dIn.readLine()).equals(""))
		{
			String headerKeyValue[] = line.split(": ");
			String header = headerKeyValue[0];
			String headerValue = headerKeyValue[1];
			
			request.addHeader(header,headerValue);
		}
	}

	

}
