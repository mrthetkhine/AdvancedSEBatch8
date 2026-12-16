package com.turing.advancedse8.tdd.webserver;


import java.io.DataOutputStream;
import java.io.OutputStream;
import java.util.Map;
import java.util.Map.Entry;

public class ResponseWriter {

	public void write(HttpResponse response, OutputStream out) {
		
		try(DataOutputStream dOut =new DataOutputStream(out))
		{
			//status line
			dOut.writeBytes(response.getHttpVersion()+" "+response.getStatusCode()+" "+response.getStatusCodeDescription()+"\r\n");
			
			//header
			for(Entry<String, String> header : response.headers.entrySet())
			{
				dOut.writeBytes(header.getKey()+": "+header.getValue()+"\r\n");
			}
			//no header
			dOut.writeBytes("\r\n");
			
			//body
			dOut.writeBytes(response.getBody()+"\r\n");
			dOut.flush();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}

}
