package com.example.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class GoogleBooksService {
  private final RestTemplate restTemplate;

  public GoogleBooksService() {
    this.restTemplate = new RestTemplate();
  }

  public String getBookFromGoogle(String isbn) {

    try {

      String url = "https://openlibrary.org/isbn/" + isbn + ".json";

      return restTemplate.getForObject(url, String.class);

    } catch (Exception e) {

      return "Erreur lors de la récupération du livre : " + e.getMessage();
    }
  }
}
