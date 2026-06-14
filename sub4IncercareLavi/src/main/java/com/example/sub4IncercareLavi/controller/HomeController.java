package com.example.sub4IncercareLavi.controller;

import com.example.sub4IncercareLavi.service.ClientService;
import com.example.sub4IncercareLavi.service.SolicitareService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class HomeController {
    private final ClientService clientService;
    private final SolicitareService solicitareService;

    public HomeController(ClientService clientService,SolicitareService solicitareService) {
        this.clientService = clientService;
        this.solicitareService=solicitareService;
    }

    @GetMapping({"/", "/home"})
    public String home(Model model){
        model.addAttribute("clienti",clientService.getAll());
        model.addAttribute("solicitari",solicitareService.getAll());
        return "home";
    }

    @PostMapping("/solicitari/anuleaza/{id}")
    public String anuleaza(@PathVariable Long id){
        solicitareService.anuleazaSolicitare(id);
        return "redirect:/home";
    }
}
