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
    // 1. Appel à l'API Google Books
    String url = "https://www.googleapis.com/books/v1/volumes?q=isbn:" + isbn;
    GoogleBookResponse response = restTemplate.getForObject(url, GoogleBookResponse.class);

    if (response != null && response.getItems() != null && !response.getItems().isEmpty()) {
      // 2. Extraction du premier résultat (BookItem)
      BookItem item = response.getItems().get(0);

      // 3. Transformation du DTO Google en Entité Book pour Neon
      Book bookToSave =
          Book.builder()
              .isbn(isbn)
              .title(item.getVolumeInfo().getTitle())
              .author(String.join(", ", item.getVolumeInfo().getAuthors()))
              .description(item.getVolumeInfo().getDescription())
              .build();

      // 4. Sauvegarde dans Neon et retour de l'entité
      return repository.save(bookToSave);
    }
    return null;
  }
}
