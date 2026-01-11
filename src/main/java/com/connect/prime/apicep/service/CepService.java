package com.connect.prime.apicep.service;

import com.connect.prime.apicep.client.ViaCepClient;
import com.connect.prime.apicep.dto.EnderecoResponse;
import org.springframework.stereotype.Service;

@Service
public class CepService {

    private final ViaCepClient viacepClient;

    public CepService(ViaCepClient viacepClient) {
        this.viacepClient = viacepClient;
    }

    public EnderecoResponse buscaCep(String cep) {
        return viacepClient.getCep(cep);
    }

}
