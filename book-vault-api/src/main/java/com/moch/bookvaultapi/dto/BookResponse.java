package com.moch.bookvaultapi.dto;

import com.moch.bookvaultapi.entity.Book;

public class BookResponse {
    private long id;
    private String title;
    private Long author_id;

    public BookResponse(){

    }
    
    public BookResponse(Book book){
        this.id = book.getId();
        this.title = book.getTitle();
        this.author_id = book.getAuthor().getId();
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Long getAuthor_id() {
        return author_id;
    }

    public void setAuthor_id(Long author_id) {
        this.author_id = author_id;
    }
}
