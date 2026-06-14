package com.example.sub4IncercareLavi.request;

public class ClientRequest {
    private String nume;
    private String email;

    public ClientRequest(){}

    public ClientRequest(String nume, String email) {
        this.nume = nume;
        this.email = email;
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
