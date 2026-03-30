package com.capgemini.apitesting.week1.setup;

import org.testng.annotations.DataProvider;

public class dataProvider {
	
	@DataProvider
	public Object[][] dataProvider_bookingticket(){
	
	Object [][] obj = new Object [5][2];
	
	obj[0][0]="TN";
	obj[0][1]="KARNATAKA";
	obj[1][0]="MP";
	obj[1][1]="KERALA";
	obj[2][0]="UP";
	obj[2][1]="JK";
	
	return obj;
	}

}
