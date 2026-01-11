package com.connect.prime.apicep.client;

import com.connect.prime.apicep.dto.IpApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "ip-client", url = "${ip.client.url}")
public interface IpApiClient {

    @GetMapping("/json/{ip}")
    IpApiResponse getIp(@PathVariable String ip, @RequestParam(value = "lang", defaultValue = "pt-BR") String lang);

}
