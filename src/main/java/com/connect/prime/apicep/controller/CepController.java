package com.connect.prime.apicep.controller;

import com.connect.prime.apicep.dto.EnderecoResponse;
import com.connect.prime.apicep.service.CepService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cep")
public class CepController {

    private final CepService cepService;

    public CepController(CepService cepService) {
        this.cepService = cepService;
    }

    @GetMapping("/{cep}")
    public EnderecoResponse buscaCep(@PathVariable String cep) {
        cep = cep.replaceAll("[^0-9]","");
        return cepService.buscaCep(cep);
    }

}
