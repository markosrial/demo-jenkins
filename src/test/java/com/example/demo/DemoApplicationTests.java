package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DemoApplicationTests {

	@Autowired
	private MainConfig config;

	@Test
	void contextLoads() {
	}

	@Test
	void configLoad() {
		assert config.getAppKey().equals("APP-KEY");
	}

}
