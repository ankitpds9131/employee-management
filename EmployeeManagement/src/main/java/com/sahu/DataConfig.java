package com.sahu;

import org.hibernate.annotations.Comment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;

@Data

@ConfigurationProperties(prefix = "emp")

@Component
public class DataConfig {

	private String empName;

}
