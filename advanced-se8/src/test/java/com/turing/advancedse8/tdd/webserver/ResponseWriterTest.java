package com.turing.advancedse8.tdd.webserver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;

import org.junit.jupiter.api.Test;

public class ResponseWriterTest {
	
	@Test
	public void testWriteResponseOk()
	{
		HttpResponse response = new HttpResponse();
		response.setHttpVersion("HTTP/1.1");
		response.setStatusCode(200);
		response.setStatusCodeDescription("OK");
		response.addHeader("Content-Type", "text/html");
		response.setBody("Hello World");
		
		ResponseWriter writer = new ResponseWriter();
		
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		writer.write(response,out);
		
		String data = out.toString();
		String httpResponse="HTTP/1.1 200 OK\r\n"
				+"Content-Type: text/html\r\n"
				+"\r\n"
				+"Hello World\r\n";
		/**
		assertTrue(data.contains("Content-Type: text/html"));
		assertTrue(data.contains("Hello World"));
		*/
		assertEquals(httpResponse,data);
	}
}
