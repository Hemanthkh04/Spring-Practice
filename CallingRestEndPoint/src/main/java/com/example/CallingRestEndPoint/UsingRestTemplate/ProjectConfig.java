package com.example.CallingRestEndPoint.UsingRestTemplate;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableFeignClients(basePackages = "com.example.CallingRestEndPoint.UsingRestTemplate.proxy")
public class ProjectConfig {
}
