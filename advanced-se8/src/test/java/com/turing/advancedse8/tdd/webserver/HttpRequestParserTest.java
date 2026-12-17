package com.turing.advancedse8.tdd.webserver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.InputStream;
import java.io.ByteArrayInputStream;
import org.junit.jupiter.api.Test;

public class HttpRequestParserTest {
	private static final String HTTP_1_1 = "HTTP/1.1";
	private static final String POST = "POST";
	private static final String GET = "GET";
	
	HttpRequestParser parser =new HttpRequestParser();
	
	private InputStream createInputStream(String request) {
		InputStream in =new ByteArrayInputStream(request.getBytes());
		return in;
	}
	
	@Test
	void testStartLineGetRequest()
	{
		String request = "GET / HTTP/1.1\r\n"
						+"\r\n";
		InputStream in = createInputStream(request);
		HttpRequest httpRequest = parser.parse(in);
		
		assertEquals(GET,httpRequest.getHttpMethod());
		assertEquals("/",httpRequest.getUrl());
		assertEquals(HTTP_1_1,httpRequest.getHttpVersion());
		
	}
	
	@Test
	void testStartLinePostRequest()
	{	
		String request = "POST /api HTTP/1.1\r\n"
							+"\r\n";
		InputStream in = createInputStream(request);
		HttpRequest httpRequest = parser.parse(in);
		
		assertEquals(POST,httpRequest.getHttpMethod());
		assertEquals("/api",httpRequest.getUrl());
		assertEquals(HTTP_1_1,httpRequest.getHttpVersion());
		
	}
	

	@Test
	void testGetRequestWithHeaders()
	{
		String request = "GET / HTTP/1.1\r\n"
						 +"Content-Type: text/html\r\n"
						 +"Host: localhost\r\n"
						 +"Accept: */*\r\n"
						 +"\r\n";
				
		InputStream in = createInputStream(request);
		HttpRequest httpRequest = parser.parse(in);
		
		assertEquals(GET,httpRequest.getHttpMethod());
		assertEquals("/",httpRequest.getUrl());
		assertEquals(HTTP_1_1,httpRequest.getHttpVersion());
		
		assertEquals("text/html",httpRequest.getHeader("Content-Type"));
		assertEquals("localhost",httpRequest.getHeader("Host"));
		assertEquals("*/*",httpRequest.getHeader("Accept"));
	}
	@Test
	void testGetRequestWithHeadersAndBody()
	{
		String body= "{}";
		String request = "GET / HTTP/1.1\r\n"
						 +"Content-Type: text/html\r\n"
						 +"Host: localhost\r\n"
						 +"Accept: */*\r\n"
						 +"Content-Length: "+body.length()+"\r\n"
						 +"\r\n"
						 +body;
				
		InputStream in = createInputStream(request);
		HttpRequest httpRequest = parser.parse(in);
		
		assertEquals(GET,httpRequest.getHttpMethod());
		assertEquals("/",httpRequest.getUrl());
		assertEquals(HTTP_1_1,httpRequest.getHttpVersion());
		
		assertEquals("text/html",httpRequest.getHeader("Content-Type"));
		assertEquals("localhost",httpRequest.getHeader("Host"));
		assertEquals("*/*",httpRequest.getHeader("Accept"));
		
		assertEquals(body,httpRequest.getBody());
	}
	
	@Test
	void testPostRequestWithBody()
	{
		String body= "a=2&b=3";
		String request = "POST / HTTP/1.1\r\n"
						 +"Content-Type: application/x-www-form-urlencoded\r\n"
						 +"Host: localhost\r\n"
						 +"Accept: */*\r\n"
						 +"Content-Length: "+body.length()+"\r\n"
						 +"\r\n"
						 +body;
				
		InputStream in = createInputStream(request);
		HttpRequest httpRequest = parser.parse(in);
		
		assertEquals(POST,httpRequest.getHttpMethod());
		assertEquals("/",httpRequest.getUrl());
		assertEquals(HTTP_1_1,httpRequest.getHttpVersion());
		
		assertEquals("application/x-www-form-urlencoded",httpRequest.getHeader("Content-Type"));
		assertEquals("localhost",httpRequest.getHeader("Host"));
		assertEquals("*/*",httpRequest.getHeader("Accept"));
		
		assertEquals(body,httpRequest.getBody());
		
		assertEquals("2",httpRequest.getFormVariable("a"));
		assertEquals("3",httpRequest.getFormVariable("b"));
	}
	@Test
	void testInvalidRequest()
	{
		String body= "{}";
		String request = "GET HTTP/1.1\r\n"
						 +"Content-Type: text/html"
						 +"Host: localhost\r\n"
						 +"Accept: */*\r\n"
						 +"Content-Length: "+body.length()+"\r\n"
						 +"\r\n"
						 +body;
				
		InputStream in = createInputStream(request);
		
		assertThrows(Exception.class,()->{
			HttpRequest httpRequest = parser.parse(in);
		});
		
		
	}
}
