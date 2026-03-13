package com.decode.ecommerce.link_generator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

import com.decode.ecommerce.link_generator.config.MpesaConfig;

@SpringBootApplication
@EnableConfigurationProperties(MpesaConfig.class)
public class LinkGeneratorApplication {

public static void main(String[] args) {
SpringApplication.run(LinkGeneratorApplication.class, args);
}

}
