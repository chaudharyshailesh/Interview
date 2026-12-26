package test.com;

import java.util.HashMap;

public class Example {
	public static void main(String[] args) {
		String xml="<fetchDMTBookingsResult>{"+"SuperPnr:"+"1234"+"}"+"</fetchDMTBookingsResult>";
		String s1="<fetchDMTBookingsResult>";
		String s2="</fetchDMTBookingsResult>";
		System.out.println(xml.substring(xml.indexOf(s1)+s1.length(), xml.indexOf(s2)));
	}

 
}
