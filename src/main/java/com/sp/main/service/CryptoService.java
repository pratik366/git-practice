package com.sp.main.service;

import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class CryptoService {

    public double getCrptoprice(String cryptoName) {
        cryptoName = cryptoName.toLowerCase();

        String urlString =
            "https://api.coingecko.com/api/v3/simple/price?ids="
            + cryptoName + "&vs_currencies=usd";

        RestTemplate restTemplate = new RestTemplate();

        Map<String, Map<String, Object>> response =
            restTemplate.getForObject(urlString, Map.class);

        if (response == null || !response.containsKey(cryptoName)) {
            return 0.0;
        }

        Number price = (Number) response.get(cryptoName).get("usd");
        return price.doubleValue();
    }
}

