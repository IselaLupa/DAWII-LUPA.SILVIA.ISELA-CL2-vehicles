package com.isela.springcloud.msvc_vehicles;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.context.WebServerInitializedEvent;
import org.springframework.context.event.EventListener;

@SpringBootApplication
public class MsvcVehiclesApplication {

    private int port;

    public static void main(String[] args) {
        SpringApplication.run(MsvcVehiclesApplication.class, args);
    }

    @EventListener
    public void onApplicationEvent(WebServerInitializedEvent event) {
        this.port = event.getWebServer().getPort();
        System.out.println(" Microservicio msvc-vehicles ejecutándose en el puerto: " + port);
    }
}
