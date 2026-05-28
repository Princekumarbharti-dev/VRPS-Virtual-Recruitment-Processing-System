package com.virtusa.vrps.entity;



import javax.persistence.*;

@Entity
@Table(name = "tech_employees")
public class TechEmployee {

    @Id
    @Column(name = "employee_id")
    private String employeeId;

    private String name;
    private String email;

    public TechEmployee() {}

    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
