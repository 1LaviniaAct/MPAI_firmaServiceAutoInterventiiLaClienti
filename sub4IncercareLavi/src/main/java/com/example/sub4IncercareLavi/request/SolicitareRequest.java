package com.example.sub4IncercareLavi.request;

public class SolicitareRequest {
    private String problema;
    private String loc;
    private Long clientId;
    public SolicitareRequest(){}

    public SolicitareRequest(String problema, String loc, Long clientId) {
        this.problema = problema;
        this.loc = loc;
        this.clientId = clientId;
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

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }
}
