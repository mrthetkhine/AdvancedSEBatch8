package com.turing.advancedse8.tdd.webserver;

import java.util.HashMap;

public class HttpResponse extends HttpMessage{
	
	
	Integer statusCode;
	String statusCodeDescription;
	
	
	public Integer getStatusCode() {
		return statusCode;
	}
	public void setStatusCode(Integer statusCode) {
		this.statusCode = statusCode;
	}
	public String getStatusCodeDescription() {
		return statusCodeDescription;
	}
	public void setStatusCodeDescription(String statusCodeDescription) {
		this.statusCodeDescription = statusCodeDescription;
	}
	@Override
	public String toString() {
		return "HttpResponse [httpVersion=" + httpVersion + ", body=" + body + ", statusCode=" + statusCode
				+ ", statusCodeDescription=" + statusCodeDescription + ", headers=" + headers + "]";
	}
	
}
