package com.itp.Appconfig;

import java.time.LocalDate;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages="com.itp")
public class AppConfig {
	public AppConfig()
	{
		System.out.println("AppConfig.AppConfig()");
		
	}
	
	@Bean
	public LocalDate createLocalDate()
	{
		return LocalDate.now();
	}
}
