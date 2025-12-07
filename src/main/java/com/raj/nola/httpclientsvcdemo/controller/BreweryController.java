package com.raj.nola.httpclientsvcdemo.controller;

import com.raj.nola.httpclientsvcdemo.model.Brewery;
import com.raj.nola.httpclientsvcdemo.service.BreweryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/v1/api")
public class BreweryController {

    private static final Logger LOG = LoggerFactory.getLogger(BreweryController.class);

    private final BreweryService breweryService;

    public BreweryController(BreweryService breweryService) {
        this.breweryService = breweryService;
    }

    @GetMapping("/breweries")
    public List<Brewery> listBreweries(@RequestParam String city){
        LOG.info("List all breweries");
        return breweryService.listBreweries(city);
    }

}
