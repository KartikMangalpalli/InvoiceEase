package com.invoiceease.model;
import jakarta.persistence.*;
@Entity @Table(name="customers") public class Customer {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) @JoinColumn(name="user_id") private User user;
 @Column(nullable=false,length=120) private String name;
 @Column(length=150) private String email;
 @Column(length=30) private String phone;
 @Column(length=500) private String address;
 public Long getId(){return id;} public User getUser(){return user;} public void setUser(User v){user=v;} public String getName(){return name;} public void setName(String v){name=v;} public String getEmail(){return email;} public void setEmail(String v){email=v;} public String getPhone(){return phone;} public void setPhone(String v){phone=v;} public String getAddress(){return address;} public void setAddress(String v){address=v;}
}