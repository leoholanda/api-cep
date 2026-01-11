package com.connect.prime.apicep.service;

import com.connect.prime.apicep.client.IpApiClient;
import com.connect.prime.apicep.client.IpifyClient;
import com.connect.prime.apicep.dto.IpApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class LocalizacaoIpService {

    private final IpifyClient ipifyClient;
    private final IpApiClient ipApiClient;

    public LocalizacaoIpService(IpifyClient ipifyClient, IpApiClient ipApiClient) {
        this.ipifyClient = ipifyClient;
        this.ipApiClient = ipApiClient;
    }

    public IpApiResponse localizarIp(String ip) {
        log.info("Buscando IP: {}", ip);
        return ipApiClient.getIp(ip, "pt-BR");
    }

    @Cacheable(value = "geo-ip")
    public IpApiResponse localizarIpUsuario() {
        log.info("Buscando IP do usuário");
        var ip = ipifyClient.getIp().ip();
        return ipApiClient.getIp(ip, "pt-BR");
    }


}
