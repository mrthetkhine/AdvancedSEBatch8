package com.turing.advancedse8.tdd.webserver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.turing.advancedse8.tdd.webserver.handler.RequestHandler;

public class PostHandlerTest {
	RequestHandler handler = new RequestHandler();
	
	private HttpRequest createHttpPostRequest() {
		HttpRequest request = new HttpRequest();
		request.setHttpMethod("POST");
		request.setUrl("/");
		request.setHttpVersion("HTTP/1.1");
		return request;
	}
	@Test
	void testGetRequest()
	{
		HttpRequest request = createHttpPostRequest();
		
		request.setUrl("/HelloWorld");
		HttpResponse response = handler.handle(request);
		
		assertEquals(200,response.getStatusCode());
		assertEquals("OK",response.getStatusCodeDescription());
		assertEquals("text/html",response.getHeader("Content-Type"));
		assertNotNull(response.getBody());
		assertTrue(response.getBody().contains("Hello World"));
	}
}
