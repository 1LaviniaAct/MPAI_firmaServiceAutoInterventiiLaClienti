package com.example.sub4IncercareLavi;

import com.example.sub4IncercareLavi.model.Client;
import com.example.sub4IncercareLavi.model.Solicitare;
import com.example.sub4IncercareLavi.model.StareSolicitare;
import com.example.sub4IncercareLavi.repository.ClientRepository;
import com.example.sub4IncercareLavi.repository.SolicitareRepository;
import com.example.sub4IncercareLavi.response.SolicitareResponse;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Objects;

@Component
public class DataLoader implements CommandLineRunner {
    private final ClientRepository clientRepository;
    private final SolicitareRepository solicitareRepository;

    public DataLoader(ClientRepository clientRepository,SolicitareRepository solicitareRepository) {
        this.clientRepository = clientRepository;
        this.solicitareRepository=solicitareRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(Objects.requireNonNull(getClass().getResourceAsStream("/clienti.txt"))));
        String linie = reader.readLine();
        while(linie != null){
            String[] parts = linie.split(",");
            Client c = new Client();
            c.setNume(parts[0]);
            c.setEmail(parts[1]);
            clientRepository.save(c);
            linie= reader.readLine();
        }
        reader.close();

        BufferedReader readerSolicitari = new BufferedReader(new InputStreamReader(Objects.requireNonNull(getClass().getResourceAsStream("/solicitari.txt"))));
        String linieSolicitari = readerSolicitari.readLine();
        while(linieSolicitari!=null){
            if(!linieSolicitari.trim().isEmpty()){
                String [] parts = linieSolicitari.split(",");
                if(parts.length>=4){
                    String problema = parts[0].trim();
                    String loc = parts[1].trim();
                    StareSolicitare stare= StareSolicitare.valueOf(parts[2].trim().toUpperCase());
                    Long clientId = Long.valueOf(parts[3].trim());

                    Solicitare solicitare=new Solicitare();
                    solicitare.setProblema(problema);
                    solicitare.setLoc(loc);
                    solicitare.setStare(stare);
                    clientRepository.findById(clientId).ifPresent(solicitare::setClient);
                    solicitareRepository.save(solicitare);
                }
            }
            linieSolicitari=readerSolicitari.readLine();
        }
        readerSolicitari.close();
    }
}
