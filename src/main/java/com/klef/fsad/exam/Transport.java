package com.klef.fsad.exam;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name="transport")
public class Transport 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    @Temporal(TemporalType.DATE)
    private Date date;

    private String status;

    private String type;
    private double fare;

    public Transport() {}

    public Transport(String name, Date date, String status, String type, double fare) {
        this.name = name;
        this.date = date;
        this.status = status;
        this.type = type;
        this.fare = fare;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public Date getDate() { return date; }
    public String getStatus() { return status; }
    public String getType() { return type; }
    public double getFare() { return fare; }
}