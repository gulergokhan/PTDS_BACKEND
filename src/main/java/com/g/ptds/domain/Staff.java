package com.g.ptds.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.util.Locale;

@Entity

@Table (

        name = "staff",

        uniqueConstraints = {

                @UniqueConstraint(name = "uk_staff_email", columnNames = "e_mail"),
                @UniqueConstraint(name = "uk_staff_tc_kn",columnNames = "tc_kn"),
                @UniqueConstraint(name = "uk_staff_phone_number",columnNames = "phone_number")
        }
)

public class Staff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Size(max = 60)
    @Column(name = "first_name",nullable = false ,length =60)
    private String firstName;

    @NotBlank @Size(max = 60)
    @Column(name = "last_name",nullable = false,length =60)
    private String lastName;

    @NotBlank
    @Email @Size(max = 100)
    @Column(name="email",nullable = false,length = 100)
    private String email;

    @NotBlank
    @Pattern(regexp = "\\d{11}",message = "Phone Number has to be 11 digits.")
    @Column(name ="phone_number",nullable = false , length = 11)
    private String phoneNumber;

    @NotBlank @Size(max = 100)
    @Column(name ="department",nullable = false , length = 100)
    private String department;

    @NotBlank
    @Size(max = 60)
    @Column(name ="title",nullable = false , length = 60)
    private String title;

    @NotBlank
    @Pattern(regexp = "[1-9]\\d{10}",message = "T.C. Identity Number has to be 11 digits and cannot start with 0")
    @Column(name = "tc_kn",nullable = false,length = 11)
    private String tcKn;

    @PastOrPresent
    @Column(name="hire_date",nullable =false)
    private LocalDate hireDate;

    @Column(name= "active",nullable = false)
    private boolean active = true;

    @Enumerated(EnumType.STRING)
    @Column(name="role", nullable=false)
    private Role role = Role.EMPLOYEE;

    public enum Role { ADMIN, MANAGER, EMPLOYEE }

    public Staff() {}

    @PrePersist
    @PreUpdate
    private void normalize() {

        if(email !=null) email = email.trim().toLowerCase(Locale.ROOT);
        if(firstName != null) firstName = firstName.trim();
        if(lastName != null) lastName = lastName.trim();
        if(department != null) department = department.trim();
        if(title != null) title = title.trim();
        if(phoneNumber != null) phoneNumber = phoneNumber.replaceAll("\\D", "");
        if(tcKn != null) tcKn = tcKn.replaceAll("\\D","");

    }

    public Long  getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public String getFirstName() {return firstName;}
    public void setFirstName(String firstName) {this.firstName = firstName;}

    public String getLastName() {return lastName;}
    public void setLastName(String lastName) {this.lastName = lastName;}

    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}

    public String getPhoneNumber() {return phoneNumber;}
    public void setPhoneNumber(String phoneNumber) {this.phoneNumber = phoneNumber;}

    public String getDepartment() {return department;}
    public void setDepartment(String department) {this.department = department;}

    public String getTitle() {return title;}
    public void setTitle(String title) {this.title = title;}

    public String getTcKn() {return tcKn;}
    public void setTcKn(String tcKn) {this.tcKn = tcKn;}

    public LocalDate getHireDate() {return hireDate;}
    public  void setHireDate(LocalDate hireDate) {this.hireDate = hireDate;}

    public boolean isActive() {return active;}
    public void setActive(boolean active) {this.active = active;}

    public Role getRole() {return role;}
    public void setRole(Role role){this.role = role;}




}





