package com.turing.advancedse8.tdd.webserver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.turing.advancedse8.tdd.webserver.handler.RequestHandler;

public class GetHandlerTest {
	RequestHandler handler = new RequestHandler();
	
	private HttpRequest createHttpGetRequest() {
		HttpRequest request = new HttpRequest();
		request.setHttpMethod("GET");
		request.setUrl("/");
		request.setHttpVersion("HTTP/1.1");
		return request;
	}
	@Test
	void testGetRequest()
	{
		HttpRequest request = createHttpGetRequest();
		
		HttpResponse response = handler.handle(request);
		
		assertEquals(200,response.getStatusCode());
		assertEquals("OK",response.getStatusCodeDescription());
		assertEquals("text/html",response.getHeader("Content-Type"));
		assertNotNull(response.getBody());
		assertTrue(response.getBody().contains("Hello World"));
	}
	
	@Test
	void testGetRequestForFile()
	{
		HttpRequest request = createHttpGetRequest();
		request.setUrl("/hi.html");
		
		HttpResponse response = handler.handle(request);
		
		assertEquals(200,response.getStatusCode());
		assertEquals("OK",response.getStatusCodeDescription());
		assertEquals("text/html",response.getHeader("Content-Type"));
		assertNotNull(response.getBody());
		assertTrue(response.getBody().contains("Hi"));
	}
	@Test
	void testGetRequestForStyleSheet()
	{
		HttpRequest request = createHttpGetRequest();
		request.setUrl("/style.css");
		
		HttpResponse response = handler.handle(request);
		
		assertEquals(200,response.getStatusCode());
		assertEquals("OK",response.getStatusCodeDescription());
		
		assertNotNull(response.getBody());
		assertTrue(response.getBody().contains("body"));
		assertEquals("text/css",response.getHeader("Content-Type"));
	}
	@Test
	void testNotFound()
	{
		HttpRequest request = createHttpGetRequest();
		request.setUrl("/none.html");
		
		HttpResponse response = handler.handle(request);
		
		assertEquals(404,response.getStatusCode());
		assertEquals("Not Found",response.getStatusCodeDescription());
		
		assertNull(response.getBody());
		
	}
}
