package in.sp.resources;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.sp.baseclass.Address;
import in.sp.baseclass.Student;

@Configuration
public class SpringConfigFile {
	
	@Bean
	public Address getAddress() {
		Address address = new Address();
		address.setCity("Pune");
		address.setState("Maharashtra");
		address.setCountry("India");
		
		return address;
	}
	
	@Bean
	public Student getStudent() {
		Student student = new Student();
		student.setId(101);
		student.setName("John");
		return student;
	}
}

