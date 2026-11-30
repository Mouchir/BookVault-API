package com.moch.bookvaultapi.service;

import com.moch.bookvaultapi.entity.Author;
import com.moch.bookvaultapi.exceptions.AuthorNotFoundException;
import com.moch.bookvaultapi.repository.AuthorRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthorService {
    
    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository){
        this.authorRepository = authorRepository;
    }

    public Author getAuthorById(long id){
        return authorRepository
                .findById(id)
                .orElseThrow(
                        () -> new AuthorNotFoundException("Author with id '"+id+"' does not exist !!!")
                            );
    }

    public Author saveAuthor(Author author){
        return authorRepository.save(author);
    }
    
    public Author updateAuthor(Author new_author, long id){

        Author old_author = authorRepository
                .findById(id)
                .orElseThrow(
                        () -> new AuthorNotFoundException("Author with id '"+id+"' does not exist !!!")
                );
        old_author.setName(new_author.getName());
        
        return authorRepository.save(old_author);
    }

    public void deleteAuthor(long id){
        if(!authorRepository.existsById(id))
            throw new AuthorNotFoundException("Author with id '"+id+"' does not exist !!!");
        authorRepository.deleteById(id);
    }
    
}
