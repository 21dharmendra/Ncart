package packServlet;

import javax.servlet.ServletRequest;
import javax.servlet.ServletRequestAttributeEvent;
import javax.servlet.ServletRequestAttributeListener;
import javax.servlet.ServletRequestEvent;
import javax.servlet.ServletRequestListener;
import javax.servlet.annotation.WebListener;

//@WebListener
public class ServletRequestLis implements ServletRequestListener,ServletRequestAttributeListener 
{
	@Override
	public void requestInitialized(ServletRequestEvent sre)
	{
		System.out.println("Request Object Initialized");
	}
	
	@Override
	public void requestDestroyed(ServletRequestEvent sre)
	{
		System.out.println("Request Object Destroyed");
	}
	
	@Override
	public void attributeAdded(ServletRequestAttributeEvent srae) 
	{
		System.out.println("Attribute added to the RequestObject");
		System.out.println("Attribute Name : "+srae.getName());
	}
	
	@Override
	public void attributeRemoved(ServletRequestAttributeEvent srae) 
	{
		System.out.println("Attribute Removed from RequestObject");
	}

}
