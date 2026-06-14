package com.example.sub4IncercareLavi.response;

import com.example.sub4IncercareLavi.model.Client;
import com.example.sub4IncercareLavi.model.StareSolicitare;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public class SolicitareResponse {
    private Long id;
    private String problema;
    private String loc;
    private StareSolicitare stare;
    private String numeClient;

    public SolicitareResponse(){}

    public SolicitareResponse(Long id, String problema, String loc, StareSolicitare stare, String numeClient) {
        this.id = id;
        this.problema = problema;
        this.loc = loc;
        this.stare = stare;
        this.numeClient = numeClient;
    }

    public SolicitareResponse(String problema, String loc, StareSolicitare stare, String numeClient) {
        this.problema = problema;
        this.loc = loc;
        this.stare = stare;
        this.numeClient = numeClient;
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

    public String getNumeClient() {
        return numeClient;
    }

    public void setNumeClient(String numeClient) {
        this.numeClient = numeClient;
    }
}
