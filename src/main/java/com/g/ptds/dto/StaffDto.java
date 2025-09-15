package com.g.ptds.dto;

import java.time.LocalDate;

public class StaffDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String department;
    private String title;
    private String tcKn;
    private LocalDate hireDate;
    private boolean active;

    public StaffDto() {}

    public StaffDto(
            Long id,
            String firstName,
            String lastName,
            String email,
            String phoneNumber,
            String department,
            String title,
            String tcKn,
            LocalDate hireDate,
            boolean active
    )

    {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.department = department;
        this.title = title;
        this.tcKn = tcKn;
        this.hireDate = hireDate;
        this.active = active;

    }

    public Long getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getDepartment() { return department; }
    public String getTitle() { return title; }
    public String getTcKn() { return tcKn; }
    public LocalDate getHireDate() { return hireDate; }
    public boolean isActive() { return active; }
}
