package com.moch.bookvaultapi.controller;

import com.moch.bookvaultapi.entity.Author;
import com.moch.bookvaultapi.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/author")
public class AuthorController {
    
    private AuthorService authorService;

    public AuthorController(AuthorService authorService){
        this.authorService = authorService;
    }
    
    @GetMapping("/{id}")
    public Author getAuthorById(@PathVariable Long id){
        return authorService.getAuthorById(id);
    }

    @PostMapping
    public Author createNewAuthor(@Valid @RequestBody Author author){
        return authorService.saveAuthor(author);
    }
    
    @PutMapping("/{id}")
    public Author updateAuthor(@PathVariable Long id, @Valid @RequestBody Author author){
        return authorService.updateAuthor(author, id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Author> deleteAuthor(@PathVariable Long id){
        authorService.deleteAuthor(id);
        return ResponseEntity.noContent().build();
    }
}
