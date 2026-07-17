package com.example.demo.endpoint.rest.controller.health;

import com.example.demo.service.GoogleBooksService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookController {
  private final GoogleBooksService googleBooksService;

  public BookController(GoogleBooksService service) {
    this.googleBooksService = service;
  }

  @GetMapping("/books")
  public String searchBook(@RequestParam("isbn") String isbn) {
    return googleBooksService.getBookFromGoogle(isbn);
  }
}
