package in.sp.baseclass;

import org.springframework.beans.factory.annotation.Autowired;

public class Student {
	private int id;
	private String name;
	
	@Autowired
	private Address address;
	
	
	public void setId(int id) {
		this.id = id;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	
	public void display() {
		System.out.println("Id : "+id);
		System.out.println("Name : "+name);
		System.out.println("Address : "+address);
	}
	
	
}
