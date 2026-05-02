package com.klef.fsad.exam;

import javax.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "restaurant")
public class Restaurant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "name")
    private String name;

    @Column(name = "date")
    private LocalDate date;

    @Column(name = "status")
    private String status;

    @Column(name = "location")
    private String location;

    @Column(name = "cuisine")
    private String cuisine;

    // -------- Constructors --------
    public Restaurant() {}

    public Restaurant(String name, LocalDate date, String status,
                      String location, String cuisine) {
        this.name     = name;
        this.date     = date;
        this.status   = status;
        this.location = location;
        this.cuisine  = cuisine;
    }

    // -------- Getters & Setters --------
    public int getId()               { return id; }
    public void setId(int id)        { this.id = id; }

    public String getName()          { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getDate()             { return date; }
    public void setDate(LocalDate date)    { this.date = date; }

    public String getStatus()              { return status; }
    public void setStatus(String status)   { this.status = status; }

    public String getLocation()            { return location; }
    public void setLocation(String loc)    { this.location = loc; }

    public String getCuisine()             { return cuisine; }
    public void setCuisine(String cuisine) { this.cuisine = cuisine; }

    @Override
    public String toString() {
        return "Restaurant [id=" + id + ", name=" + name +
               ", date=" + date + ", status=" + status +
               ", location=" + location + ", cuisine=" + cuisine + "]";
    }
}