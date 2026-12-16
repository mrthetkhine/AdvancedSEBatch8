package com.turing.advancedse8.tdd.webserver;

import java.util.HashMap;

public class HttpRequest extends HttpMessage{
	
	String url;
	
	public String getUrl() {
		return url;
	}
	public void setUrl(String url) {
		this.url = url;
	}
	
	@Override
	public String toString() {
		return "HttpRequest [httpMethod=" + httpMethod + ", url=" + url + ", httpVersion=" + httpVersion + ", body="
				+ body + ", headers=" + headers + "]";
	}
	
}
