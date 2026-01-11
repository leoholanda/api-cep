package com.connect.prime.apicep.client;

import com.connect.prime.apicep.dto.IpifyResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "ipify", url = "https://api.ipify.org")
public interface IpifyClient {

    @GetMapping(params = "format=json")
    IpifyResponse getIp();

}
