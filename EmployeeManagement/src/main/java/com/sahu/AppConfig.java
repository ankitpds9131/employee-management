package com.sahu;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component

@Data
public class AppConfig implements ApplicationRunner {
	@Autowired

	private DataConfig data;

	@Override

	public void run(ApplicationArguments args) throws Exception {
		System.out.println("Emp Name is " + data.getEmpName());

	}

}
