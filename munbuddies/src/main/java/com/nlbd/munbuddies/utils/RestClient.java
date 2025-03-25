package com.nlbd.munbuddies.utils;

import org.springframework.web.client.RestTemplate;

public class RestClient<T> {
    public T getForEntity(String url, Class<T> clz){
        RestTemplate restTemplate = new RestTemplate();
        return restTemplate.getForEntity(url, clz).getBody();
    }
}
