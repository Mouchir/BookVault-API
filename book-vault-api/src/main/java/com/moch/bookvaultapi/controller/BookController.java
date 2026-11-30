package com.moch.bookvaultapi.controller;

import com.moch.bookvaultapi.dto.BookRequest;
import com.moch.bookvaultapi.dto.BookResponse;
import com.moch.bookvaultapi.service.BookService;
import jakarta.validation.Valid;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {
    private final BookService bookService;
    
    public BookController(BookService bookService){
        this.bookService = bookService;
    }
    
    @GetMapping
    public List<BookResponse> getAllBooks(){
        return bookService.getAllBooks();
    }

    @GetMapping("/optimizedGetAll")
    public List<BookResponse> getAllBooksOptimized(){
        return bookService.getAllBooksOptimizedVersion();
    }
    
    @GetMapping("/get")
    public Page<BookResponse> getAllBooksWithPageIndexs(
            @RequestParam (defaultValue = "0") int page,
            @RequestParam (defaultValue = "5") int size){
        return bookService.getAllBooksWithLimit(page,size);
    }

    @GetMapping("/{id}")
    public BookResponse getBookById(@PathVariable Long id){
        return bookService.getBookByID(id);
    }
    
    @GetMapping("/search")
    public ResponseEntity <List<BookResponse>> getBooksByTitle(@RequestParam String title){
        if(title == null || title.isBlank())
            return ResponseEntity.badRequest().build();

        List<BookResponse> found_books = bookService.getBooksByTitle(title);
        return ResponseEntity.ok(found_books); //  how to return found_books here ???
    }

    @PostMapping
    public BookResponse createBook(@Valid @RequestBody BookRequest book){
        return bookService.saveBook(book);
    }

    @PutMapping("/{id}")
    public BookResponse updateBook(@PathVariable Long id,@Valid @RequestBody BookRequest book){
        return bookService.updateBook(id, book);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id){
        bookService.deleteBook(id);

        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/hello")
    public String home(){
        return "Hello World ????";
    }
}
