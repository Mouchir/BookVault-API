package com.moch.bookvaultapi.repository;

import com.moch.bookvaultapi.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author,Long> {

}
