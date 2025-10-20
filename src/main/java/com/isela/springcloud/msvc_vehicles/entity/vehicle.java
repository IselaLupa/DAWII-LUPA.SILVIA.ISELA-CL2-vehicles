package com.isela.springcloud.msvc_vehicles.entity;

public class vehicle {
    private Long id;
    private String licensePlate;
    private String brand;
    private String model;
    private String engineSeries;
    private Integer numberOfSeats;
    private int port;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getLicensePlate() { return licensePlate; }
    public void setLicensePlate(String licensePlate) { this.licensePlate = licensePlate; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public String getEngineSeries() { return engineSeries; }
    public void setEngineSeries(String engineSeries) { this.engineSeries = engineSeries; }

    public Integer getNumberOfSeats() { return numberOfSeats; }
    public void setNumberOfSeats(Integer numberOfSeats) { this.numberOfSeats = numberOfSeats; }

    public int getPort() { return port; }
    public void setPort(int port) { this.port = port; }
}
