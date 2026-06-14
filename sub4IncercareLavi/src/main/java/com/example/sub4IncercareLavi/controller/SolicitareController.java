package com.example.sub4IncercareLavi.controller;

import com.example.sub4IncercareLavi.request.SolicitareRequest;
import com.example.sub4IncercareLavi.service.ClientService;
import com.example.sub4IncercareLavi.service.SolicitareService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class SolicitareController {
    private final SolicitareService solicitareService;
    private final ClientService clientService;

    public SolicitareController(SolicitareService solicitareService, ClientService clientService) {
        this.solicitareService = solicitareService;
        this.clientService = clientService;
    }

    @GetMapping("/solicitari/nou")
    public String solicitareNoua(Model model){
        model.addAttribute("solicitareRequest",new SolicitareRequest());
        model.addAttribute("clienti",clientService.getAll());
        return "solicitare-noua";
    }

    @PostMapping("/solicitari/nou")
    public String salveaza(@ModelAttribute SolicitareRequest solicitareRequest){
        solicitareService.depuneSolicitare(solicitareRequest);
        return "redirect:/home";
    }
}
