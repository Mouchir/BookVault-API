package com.moch.bookvaultapi.service;

import com.moch.bookvaultapi.dto.BookRequest;
import com.moch.bookvaultapi.dto.BookResponse;
import com.moch.bookvaultapi.entity.Author;
import com.moch.bookvaultapi.entity.Book;
import com.moch.bookvaultapi.exceptions.BookNotFoundException;
import com.moch.bookvaultapi.repository.BookRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {

    private final BookRepository repository;
    private final AuthorService authorService;

    public BookService(BookRepository repository, AuthorService authorService){
        this.repository = repository;
        this.authorService = authorService;
    }
    
    public List<BookResponse> getAllBooks(){
        List<Book> temp_books = repository.findAll();
        List<BookResponse> new_books = new ArrayList<>();
        
        for(Book book : temp_books){
            new_books.add(new BookResponse(book));
        }
        return new_books;
    }

    public List<BookResponse> getAllBooksOptimizedVersion(){
        List<Book> temp_books = repository.getAllBooksOptimized();
        List<BookResponse> new_books = new ArrayList<>();

        for(Book book : temp_books)
            new_books.add(new BookResponse(book));
        return new_books;
    }

    public Page<BookResponse> getAllBooksWithLimit(int page, int size){
        if(page < 0 || size < 0)
            throw new IllegalArgumentException("Can not have negative values for page or size ("+page+","+size+")");
        if(size > 5)
            throw new IllegalArgumentException("Cannot exceed 5 books at a time");

        Pageable pageable = PageRequest.of(page,size, Sort.by("id").ascending());
        Page <Book> booksPage = repository.findAll(pageable);

        return booksPage.map( book -> new BookResponse(book));
    }

    public BookResponse saveBook(BookRequest requested_book){            //  POST
        Author requested_author = authorService.getAuthorById(requested_book.getAuthor_id());
        
        Book new_book = new Book(requested_book.getTitle(), requested_author);   //  doesn't have an ID at this point
        Book saved_book = repository.save(new_book);    //  now book has an ID

        return new BookResponse(saved_book);
    }

    public BookResponse getBookByID(long id){           //  GET
        Book temp_book = repository.findById(id)
                .orElseThrow(
                        () -> new BookNotFoundException("Book not found !!!")
                            );
        
        return new BookResponse(temp_book);
    }
    
    public List<BookResponse> getBooksByTitle(String title){
        List<BookResponse> temp_bookResponse_list = new ArrayList<BookResponse>();
        List<Book> found_books = repository.findByTitleContaining(title);

        for(Book book : found_books)
            temp_bookResponse_list.add(new BookResponse(book));
        
        return temp_bookResponse_list;
    }
    
    public BookResponse updateBook(Long id, BookRequest updatedBook){
        Book existingBook = repository.findById(id).orElseThrow(() -> new BookNotFoundException("Book with id '"+id+"' does not exist !!!"));
        Author existing_author = authorService.getAuthorById(updatedBook.getAuthor_id());
        
        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthor(existing_author);
        Book saved_book = repository.save(existingBook);

        return new BookResponse(saved_book);
    }
    
    public void deleteBook(Long id){
        if(!repository.existsById(id))
            throw new BookNotFoundException("Book with id '"+id+"' does not exist !!!");
        
        repository.deleteById(id);
    }

}
