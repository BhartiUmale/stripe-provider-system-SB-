package com.stripe.system.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConf {
	
	
	//bez ModelMpper is not autoConfigur in spring boot
	@Bean
	ModelMapper modelMapper()
	{
		return new ModelMapper();
	}
}
