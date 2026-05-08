package com.springboot.crudapp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springboot.crudapp.Model.Book;

@Repository
public interface BookRepository extends JpaRepository<Book,Integer> {

}
