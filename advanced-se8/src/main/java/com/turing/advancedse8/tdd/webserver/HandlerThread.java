package com.turing.advancedse8.tdd.webserver;

import java.io.IOException;
import java.net.Socket;

public class HandlerThread extends Thread{
	
	Socket socket;
	Handler handler = new Handler();
	
	public HandlerThread(Socket socket)
	{
		this.socket = socket;
	}
	public void run()
	{
		try {
			this.handler.run(this.socket.getInputStream(), this.socket.getOutputStream());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
