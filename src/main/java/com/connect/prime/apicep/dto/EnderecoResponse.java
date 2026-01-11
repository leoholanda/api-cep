package com.connect.prime.apicep.dto;

public record EnderecoResponse(String cep,
                               String logradouro,
                               String complemento,
                               String bairro,
                               String localidade,
                               String uf) {
}
