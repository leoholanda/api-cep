package com.connect.prime.apicep.controller;

import com.connect.prime.apicep.dto.IpApiResponse;
import com.connect.prime.apicep.service.LocalizacaoIpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("localizacao-ip")
public class LocalizacaoIpController {

    private final LocalizacaoIpService localizacaoIpService;

    public LocalizacaoIpController(LocalizacaoIpService localizacaoIpService) {
        this.localizacaoIpService = localizacaoIpService;
    }

    @GetMapping("/{ip}")
    public IpApiResponse obterIp(@PathVariable String ip) {
        var response = localizacaoIpService.localizarIp(ip);
        log.info("Resposta: {}", response);
        return response;
    }

    @GetMapping
    public IpApiResponse obterIpUsuario() {
        return localizacaoIpService.localizarIpUsuario();
    }

}
