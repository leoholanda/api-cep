package com.connect.prime.apicep.dto;

import java.math.BigDecimal;

public record IpApiResponse(String query,
                            String status,
                            String country,
                            String countryCode,
                            String region,
                            String regionName,
                            String city,
                            String zip,
                            BigDecimal lat,
                            BigDecimal lon,
                            String timezone,
                            String isp,
                            String org,
                            String as) {
}
