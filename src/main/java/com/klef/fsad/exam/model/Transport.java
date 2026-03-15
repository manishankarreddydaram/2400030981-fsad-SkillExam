package com.klef.fsad.exam.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "transport_table")
public class Transport 
{
    @Id
    private Integer transportId;

    private String name;
    private LocalDate date;
    private String status;
    private String source;
    private String destination;
    private double fare;

    public Transport() 
    {
    }

    public Integer getTransportId() 
    {
        return transportId;
    }

    public void setTransportId(Integer transportId) 
    {
        this.transportId = transportId;
    }

    public String getName() 
    {
        return name;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public LocalDate getDate() 
    {
        return date;
    }

    public void setDate(LocalDate date) 
    {
        this.date = date;
    }

    public String getStatus() 
    {
        return status;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }

    public String getSource() 
    {
        return source;
    }

    public void setSource(String source) 
    {
        this.source = source;
    }

    public String getDestination() 
    {
        return destination;
    }

    public void setDestination(String destination) 
    {
        this.destination = destination;
    }

    public double getFare() 
    {
        return fare;
    }

    public void setFare(double fare) 
    {
        this.fare = fare;
    }
}