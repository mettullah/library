package com.example.library.entity;

import java.time.LocalDateTime;

public class Member {
    private Integer id;
    private String name;
    private String email;
    private String phone;
    private MembershipLevel membershipLevel;
    private MemberStatus status;
    private LocalDateTime createdAt;

    public Member() {}

    public Member(Integer id, String name, String email, String phone, MembershipLevel membershipLevel, MemberStatus status, LocalDateTime createdAt) {
        this.id = id; this.name = name; this.email = email; this.phone = phone;
        this.membershipLevel = membershipLevel; this.status = status; this.createdAt = createdAt;
    }

    // getters & setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public MembershipLevel getMembershipLevel() { return membershipLevel; }
    public void setMembershipLevel(MembershipLevel membershipLevel) { this.membershipLevel = membershipLevel; }
    public MemberStatus getStatus() { return status; }
    public void setStatus(MemberStatus status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
