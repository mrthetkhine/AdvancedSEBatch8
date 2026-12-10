package com.turing.advancedse8.tdd.webserver;

public class Demo {
	public static void main(String[]args)
	{
		WebServer server = new WebServer(8000);
		server.start();
	}
	
}
