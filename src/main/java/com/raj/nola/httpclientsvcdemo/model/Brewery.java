package com.raj.nola.httpclientsvcdemo.model;

public record Brewery(
    String id,
    String name,
    String brewery_type,
    String street,
    String city,
    String state,
    String state_province,
    String postal_code,
    String country,
    String longitude,
    String latitude,
    String phone,
    String website_url
) { }
