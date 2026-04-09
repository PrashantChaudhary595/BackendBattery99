package com.battery99.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "callback")
public class Callback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String phone;
    private String address;

    private String status1;
    private String status2;

    private LocalDateTime createdAt = LocalDateTime.now();

    // ===== GETTERS =====
    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getStatus1() { return status1; }
    public void setStatus1(String status1) { this.status1 = status1; }

    public String getStatus2() { return status2; }
    public void setStatus2(String status2) { this.status2 = status2; }

    public LocalDateTime getCreatedAt() { return createdAt; }
}