package com.turing.advancedse8.tdd.webserver;

import java.util.HashMap;

public class HttpMessage {
	String httpMethod;
	String httpVersion;
	String body;
	
	HashMap<String,String> headers = new HashMap<>();
	
	public void addHeader(String header,String value)
	{
		this.headers.put(header, value);
	}
	public String getHeader(String header)
	{
		return this.headers.get(header);
	}
	public String getHttpMethod() {
		return httpMethod;
	}
	public void setHttpMethod(String httpMethod) {
		this.httpMethod = httpMethod;
	}
	public String getHttpVersion() {
		return httpVersion;
	}
	public void setHttpVersion(String httpVersion) {
		this.httpVersion = httpVersion;
	}
	public String getBody() {
		return body;
	}
	public void setBody(String body) {
		this.body = body;
	}
}
