package com.dsk.api.scrapper.API_Scrapper_Service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients("com.dsk.api.scrapper.API_Scrapper_Service.feign")
public class ApiScrapperServiceApplication {

  public static void main(String[] args) {
    SpringApplication.run(ApiScrapperServiceApplication.class, args);
  }

}
