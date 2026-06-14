package com.example.sub4IncercareLavi.service;

import com.example.sub4IncercareLavi.model.Client;
import com.example.sub4IncercareLavi.repository.ClientRepository;
import com.example.sub4IncercareLavi.response.ClientResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClientService {
    private final ClientRepository clientRepository;

    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }
    public List<ClientResponse> getAll(){
        return clientRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    private ClientResponse toResponse(Client c){
        ClientResponse r = new ClientResponse();
        r.setId(c.getId());
        r.setNume(c.getNume());
        r.setEmail(c.getEmail());
        return r;
    }
}
