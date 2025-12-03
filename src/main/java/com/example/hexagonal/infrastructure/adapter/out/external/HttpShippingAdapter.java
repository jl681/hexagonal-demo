package com.example.hexagonal.infrastructure.adapter.out.external;

import com.example.hexagonal.application.port.out.ShippingCostPort;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;

@Component
public class HttpShippingAdapter implements ShippingCostPort {

    private final RestTemplate restTemplate;

    public HttpShippingAdapter(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public BigDecimal getCost(String zipCode) {
        // Use RestTemplate here
        ResponseEntity<ShippingResponse> response =
                restTemplate.getForEntity("https://api.shipping.com/cost/" + zipCode, ShippingResponse.class);
        return response.getBody().getAmount();
    }
}
