package com.rajuProject.springProject.project.configuration;

import com.rajuProject.springProject.project.DB;
import com.rajuProject.springProject.project.DevDB;
import com.rajuProject.springProject.project.ProdDB;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean
    @ConditionalOnProperty(name ="project.mode",havingValue = "development")
    public DB getDevDbBean(){
        return new DevDB();
    }
    @Bean
    @ConditionalOnProperty(name ="project.mode",havingValue = "prod")
    public DB getProdDbBean(){
        return new ProdDB();
    }
}
