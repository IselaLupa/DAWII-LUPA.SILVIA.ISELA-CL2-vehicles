package com.isela.springcloud.msvc_vehicles.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@RestController
public class VehicleController {

    @GetMapping("/vehicles")
    public List<Map<String, Object>> listar() {
        return List.of(
            Map.of(
                "id", 1,
                "licensePlate", "ABC-123",
                "brand", "Toyota",
                "model", "Corolla",
                "engineSeries", "1ZR-FE",
                "numberOfSeats", 5
            ),
            Map.of(
                "id", 2,
                "licensePlate", "XYZ-987",
                "brand", "Hyundai",
                "model", "Elantra",
                "engineSeries", "G4FG",
                "numberOfSeats", 5
            )
        );
    }
}