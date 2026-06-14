package com.example.sub4IncercareLavi.service;

import com.example.sub4IncercareLavi.model.Solicitare;
import com.example.sub4IncercareLavi.model.StareSolicitare;
import com.example.sub4IncercareLavi.repository.ClientRepository;
import com.example.sub4IncercareLavi.repository.SolicitareRepository;
import com.example.sub4IncercareLavi.request.SolicitareRequest;
import com.example.sub4IncercareLavi.response.SolicitareResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SolicitareService {
    private final SolicitareRepository solicitareRepository;
    private final ClientRepository clientRepository;

    public SolicitareService(SolicitareRepository solicitareRepository,ClientRepository clientRepository) {
        this.solicitareRepository = solicitareRepository;
        this.clientRepository=clientRepository;
    }

    public List<SolicitareResponse> getAll(){
        return solicitareRepository.findAll()
                .stream()
                .map(this :: toResponse)
                .collect(Collectors.toList());
    }

    private SolicitareResponse toResponse(Solicitare s){
        SolicitareResponse r = new SolicitareResponse();
        r.setId(s.getId());
        r.setLoc(s.getLoc());
        r.setProblema(s.getProblema());
        r.setStare(s.getStare());
        r.setNumeClient(s.getClient().getNume());
        return r;
    }

    public void depuneSolicitare(SolicitareRequest request){
        Solicitare s = new Solicitare();
        s.setStare(StareSolicitare.TRANSMISA);
        s.setLoc(request.getLoc());
        s.setProblema(request.getProblema());
        clientRepository.findById(request.getClientId()).ifPresent(s::setClient);
        solicitareRepository.save(s);
    }

    public void anuleazaSolicitare(Long id){
        solicitareRepository.findById(id).ifPresent(solicitare -> {
            if(solicitare.getStare()==StareSolicitare.TRANSMISA){
                solicitareRepository.delete(solicitare);
            }
        });
    }
}
