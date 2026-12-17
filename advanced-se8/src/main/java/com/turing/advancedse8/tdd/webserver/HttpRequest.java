package com.turing.advancedse8.tdd.webserver;

import java.util.HashMap;

public class HttpRequest extends HttpMessage{
	
	HashMap<String,String> formVariables = new HashMap<>();
	String url;
	
	public String getUrl() {
		return url;
	}
	public void setUrl(String url) {
		this.url = url;
	}
	@Override
	public String toString() {
		return "HttpRequest [formVariables=" + formVariables + ", url=" + url + ", httpMethod=" + httpMethod
				+ ", httpVersion=" + httpVersion + ", body=" + body + ", headers=" + headers + "]";
	}
	public void setFormVariable(String name,String value)
	{
		this.formVariables.put(name, value);
	}
	public String getFormVariable(String name)
	{
		return this.formVariables.get(name);
	}
	
	
}
