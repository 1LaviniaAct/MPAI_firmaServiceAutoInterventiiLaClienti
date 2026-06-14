package com.example.sub4IncercareLavi.model;

import jakarta.persistence.*;

@Entity
@Table(name="clienti")
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nume;
    private String email;

    public Client(){}

    public Client(Long id, String nume, String email) {
        this.id = id;
        this.nume = nume;
        this.email = email;
    }

    public Client(String nume, String email) {
        this.nume = nume;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
