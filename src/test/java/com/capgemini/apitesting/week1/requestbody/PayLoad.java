package com.capgemini.apitesting.week1.requestbody;

public class PayLoad {
	
	public static String CreateProject() {
		return "{\r\n"
				+ "  \"createdBy\": \"ABCDE\",\r\n"
				+ "  \"projectName\": \"Pani\",\r\n"
				+ "  \"status\": \"ongoing\",\r\n"
				+ "  \"teamSize\": 0\r\n"
				+ "}";
	}

}