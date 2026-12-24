package com.learning.CrudOperation.Properties;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Getter;
import lombok.Setter;

@Component
@ConfigurationProperties(prefix = "app.company")
@Getter
@Setter
public class CompanyProperties {
	
	private String name;
	private String location;
	private String supportEmail;

}
