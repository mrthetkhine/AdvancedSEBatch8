package com.turing.advancedse8.webserver;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;

public class HandlerThread extends Thread {
	Socket socket;
	
	public HandlerThread(Socket socket)
	{
		this.socket = socket;
	}
	public void run()
	{
		try
		{
			DataInputStream din = new DataInputStream(socket.getInputStream());
			DataOutputStream dout = new DataOutputStream(socket.getOutputStream());
			
			String message = din.readLine();
			System.out.println("from client "+message);
			
			String body = "<html><h1>Hello from web server</h1></html>";
			String httpResponse = "HTTP/1.1 200 OK\r\n"
					+"Content-Type: text/html\r\n"
					+"Content-Length: "+body.length()+"\r\n"
					+"Connection: Closed\r\n"
					+"\r\n"
					+body+"\r\n";
			dout.writeBytes(httpResponse);
			
			dout.flush();
			//dout.close();
			//socket.close();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
}
