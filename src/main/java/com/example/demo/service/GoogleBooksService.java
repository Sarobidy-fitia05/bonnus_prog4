package com.example.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class GoogleBooksService {
  private final RestTemplate restTemplate = new RestTemplate();

  public String getBookFromGoogle(String isbn) {
    String url = "https://www.googleapis.com/books/v1/volumes?q=isbn:" + isbn;
    return restTemplate.getForObject(url, String.class);
  }
}
