package com.g.ptds.domain;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "visitors")
public class Visitor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String purpose;
    private String company;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "host_staff_id")
    private Staff hostStaff;

    @Column(name = "host_staff_id", insertable = false, updatable = false)
    private Long hostStaffId;

    private LocalDate date;
    private LocalTime checkIn;
    private LocalTime checkOut;


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPurpose() { return purpose; }
    public void setPurpose(String purpose) { this.purpose = purpose; }

    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }

    public Staff getHostStaff() { return hostStaff; }
    public void setHostStaff(Staff hostStaff) { this.hostStaff = hostStaff; }

    public Long getHostStaffId() { return hostStaffId; }

    public void setHostStaffId(Long hostStaffId) { this.hostStaffId = hostStaffId; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public LocalTime getCheckIn() { return checkIn; }
    public void setCheckIn(LocalTime checkIn) { this.checkIn = checkIn; }

    public LocalTime getCheckOut() { return checkOut; }
    public void setCheckOut(LocalTime checkOut) { this.checkOut = checkOut; }
}
