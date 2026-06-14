package com.example.sub4IncercareLavi.model;

import jakarta.persistence.*;

@Entity
@Table(name="solicitari")
public class Solicitare {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String problema;
    private String loc;
    @Enumerated
    private StareSolicitare stare;
    @ManyToOne
    @JoinColumn(name="client_id")
    private Client client;
    public Solicitare(){}

    public Solicitare(Long id, String problema, String loc, StareSolicitare stare, Client client) {
        this.id = id;
        this.problema = problema;
        this.loc = loc;
        this.stare = stare;
        this.client = client;
    }

    public Solicitare(String problema, String loc, StareSolicitare stare, Client client) {
        this.problema = problema;
        this.loc = loc;
        this.stare = stare;
        this.client = client;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProblema() {
        return problema;
    }

    public void setProblema(String problema) {
        this.problema = problema;
    }

    public String getLoc() {
        return loc;
    }

    public void setLoc(String loc) {
        this.loc = loc;
    }

    public StareSolicitare getStare() {
        return stare;
    }

    public void setStare(StareSolicitare stare) {
        this.stare = stare;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }
}
