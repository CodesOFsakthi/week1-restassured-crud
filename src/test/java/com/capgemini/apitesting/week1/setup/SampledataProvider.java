package com.capgemini.apitesting.week1.setup;

import org.testng.annotations.Test;

public class SampledataProvider {


	
	@Test(dataProvider = "dataProvider_bookingticket", dataProviderClass = dataProvider.class)
	public void book(String src, String dest) 
	{
		
		System.out.println("Booking Ticket From "+ src + "to "+dest);
	}
	
	
	
	
}
