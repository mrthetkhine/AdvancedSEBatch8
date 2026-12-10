package com.turing.advancedse8.tdd.webserver;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class WebServer {

	int port;
	
	HttpRequestParser requestParser =new HttpRequestParser();
	
	ServerSocket serverSocket;
	boolean running = false;
	
	public WebServer(int port) {
		this.port = port;
	}
	public void start()
	{
		try
		{
			this.serverSocket = new ServerSocket(port);
			
			this.running = true;
			while(this.running)
			{
				Socket client = this.serverSocket.accept();
				HttpRequest request = this.requestParser.parse(client.getInputStream());
				
				System.out.println("request "+request);
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
	}
	public boolean isRunning()
	{
		return this.running;
	}
	public void shutdown() {
		this.running = false;
		
		try
		{
			this.serverSocket.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
