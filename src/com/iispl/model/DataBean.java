package com.iispl.model;

public class DataBean {
	
	private String name;
	private String country;
	private String address;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	@Override
	public String toString() {
		return "DataBean [name=" + name + ", country=" + country + ", address=" + address + "]";
	}
	public DataBean(String name, String country, String address) {
		super();
		this.name = name;
		this.country = country;
		this.address = address;
	}
	
	
}
