package com.turing.advancedse8.webserver;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.*;
import java.util.concurrent.CompletableFuture;
public class HttpServer {

	int port;
	ServerSocket serverSocket;
	
	boolean running = false;
	public HttpServer(int port)
	{
		this.port =port;
		try {
			this.serverSocket = new ServerSocket(this.port);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	void start() 
	{
		this.running = true;
		System.out.println("Server started in port "+this.port);
		while(this.running )
		{
			try {
				Socket socket = this.serverSocket.accept();
				System.out.println("Client connected "+socket.getPort());
				
				HandlerThread handler = new HandlerThread(socket);
				handler.start();
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	public void shutdown()
	{
		this.running = false;
		try {
			this.serverSocket.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public static void main(String[]args)
	{
		HttpServer webServer = new HttpServer(8000);
		
		CompletableFuture.runAsync(() -> {
		    // Background task (e.g., logging, sending an email)
		    System.out.println("Running asynchronously!");
		    webServer.start();
		});
		System.out.println("We will wait 5 seconds");
		try {
			Thread.sleep(10000);
			System.out.println("5 seconds over shutting down");
			webServer.shutdown();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
