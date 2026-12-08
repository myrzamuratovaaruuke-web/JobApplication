package com.example.demo.model;

/**
 * Model layer: POJO class. Follows JavaBean conventions
 * (no-arg constructor, getters and setters) so that
 * BeanPropertyRowMapper can fill it from a ResultSet.
 */
public class JobApplication {

    private int id;
    private String companyName;
    private String position;
    private double salary;
    private String status;

    public JobApplication() {
    }

    public JobApplication(int id, String companyName, String position, double salary, String status) {
        this.id = id;
        this.companyName = companyName;
        this.position = position;
        this.salary = salary;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}