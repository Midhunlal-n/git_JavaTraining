package com.daytwo;

public class addrClass_Parent {
	private String street;
	private String city;
	private String state;
	private String zipCode;

	public addrClass_Parent(String street, String city, String state, String zipCode) {
		this.street = street;
		this.city = city;
		this.state = state;
		this.zipCode = zipCode;
	}

	public String displayAddress() {
		String address = street + ", " + city + ", " + state + " - " + zipCode;
		return address;
	}

}
