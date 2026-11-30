package com.moch.bookvaultapi.repository;

import com.moch.bookvaultapi.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BookRepository extends JpaRepository<Book,Long> {

    List<Book> findByTitleContaining(String title);

    @Query("""
            SELECT b
            FROM Book b
            JOIN FETCH b.author
          """)
    List<Book> getAllBooksOptimized();
    
}
