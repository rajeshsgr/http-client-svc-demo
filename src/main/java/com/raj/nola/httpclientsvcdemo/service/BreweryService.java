package com.raj.nola.httpclientsvcdemo.service;

import com.raj.nola.httpclientsvcdemo.client.BreweryClient;
import com.raj.nola.httpclientsvcdemo.model.Brewery;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BreweryService {

    private final BreweryClient breweryHttpClient;

    public BreweryService(BreweryClient breweryHttpClient) {
        this.breweryHttpClient = breweryHttpClient;
    }

    public List<Brewery> listBreweries(String city){
        return breweryHttpClient.getBreweriesByCity(city);
    }
}
