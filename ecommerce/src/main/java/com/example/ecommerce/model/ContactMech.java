package com.example.ecommerce.model;

import jakarta.persistence.*;

@Entity
@Table(name = "contact_mech")
public class ContactMech {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer contactMechId;
    private Integer customerId;
    private String streetAddress;
    private String city;
    private String state;
    private String postalCode;
    private String phoneNumber;
    private String email;
}

