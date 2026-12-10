package com.turing.advancedse8.tdd.webserver;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.concurrent.CompletableFuture;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class WebServerTest {
	static WebServer webServer;
	static int PORT = 8000;
	
	@BeforeAll
	static void beforeAll()
	{
		webServer = new WebServer(PORT);
		CompletableFuture.runAsync(() -> {
		   
		    webServer.start();
		});
		try
		{
			Thread.sleep(3000);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	@AfterAll
	static void afterAll()
	{
		
		CompletableFuture.runAsync(() -> {
			   
		    webServer.shutdown();
		    System.out.println("Shutdown done");	
		});
		try
		{
			Thread.sleep(2000);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		assertFalse(webServer.isRunning());
		
		assertThrows(Exception.class, ()->{
			Socket socket = new Socket("localhost",PORT);
			System.out.println("Can connect");
		});
		
		
		
	}
	@Test
	public void testStart()
	{
		
		assertTrue(webServer.isRunning());
	}
	@Test
	public void testAfterStartSocketCanAccept()
	{
		
		try {
			Socket socket = new Socket("localhost",PORT);
			assertTrue(socket.isBound());
		} catch (Exception e) {
			fail();
		} 
	}
}
