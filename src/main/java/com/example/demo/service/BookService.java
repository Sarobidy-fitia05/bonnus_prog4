package com.example.demo.service;

import com.example.demo.entity.Book;
import com.example.demo.repository.BookRepository;
import com.example.demo.repository.model.BookItem;
import com.example.demo.repository.model.GoogleBookResponse;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@AllArgsConstructor
public class BookService {
  private final BookRepository repository;
  private final RestTemplate restTemplate = new RestTemplate();

  public Book fetchAndSaveBook(String isbn) {
    String url = "https://www.googleapis.com/books/v1/volumes?q=isbn:" + isbn;
    GoogleBookResponse response = restTemplate.getForObject(url, GoogleBookResponse.class);

    if (response != null && response.getItems() != null && !response.getItems().isEmpty()) {
      BookItem item = response.getItems().get(0);

      Book bookToSave =
          Book.builder()
              .isbn(isbn)
              .title(item.getVolumeInfo().getTitle())
              .author(String.join(", ", item.getVolumeInfo().getAuthors()))
              .description(item.getVolumeInfo().getDescription())
              .build();

      return repository.save(bookToSave);
    }
    return null;
  }
}
