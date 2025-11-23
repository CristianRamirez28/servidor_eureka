package edu.cocina;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;


@SpringBootApplication
@EnableEurekaServer
public class ServidorRestauranteCocinaApplication {
    public static void main(String[] args) {
        SpringApplication.run(ServidorRestauranteCocinaApplication.class, args);
    }
}
