package com.raj.nola.httpclientsvcdemo.client;

import com.raj.nola.httpclientsvcdemo.model.Brewery;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

import java.util.List;

@HttpExchange
public interface BreweryClient {
    @GetExchange(url = "/v1/breweries")
    List<Brewery> getBreweriesByCity(@RequestParam("by_city") String city);

}

