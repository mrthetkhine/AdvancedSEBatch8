package com.turing.advancedse8.tdd.webserver;

import java.util.HashMap;

public class HttpRequest {
	String httpMethod;
	String url;
	String httpVersion;
	String body;
	HashMap<String,String> headers = new HashMap<>();
	
	void addHeader(String header,String value)
	{
		this.headers.put(header, value);
	}
	String getHeader(String header)
	{
		return this.headers.get(header);
	}
	public String getHttpMethod() {
		return httpMethod;
	}
	public void setHttpMethod(String httpMethod) {
		this.httpMethod = httpMethod;
	}
	public String getUrl() {
		return url;
	}
	public void setUrl(String url) {
		this.url = url;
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
	@Override
	public String toString() {
		return "HttpRequest [httpMethod=" + httpMethod + ", url=" + url + ", httpVersion=" + httpVersion + ", body="
				+ body + ", headers=" + headers + "]";
	}
	
}
