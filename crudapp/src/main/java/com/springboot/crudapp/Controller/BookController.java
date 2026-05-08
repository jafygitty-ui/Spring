package com.springboot.crudapp.Controller;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.crudapp.Model.Book;
import com.springboot.crudapp.Repository.BookRepository;




@CrossOrigin(origins ="http://localhost:3000")
@RestController
public class BookController {
	
	@Autowired
	BookRepository repo;
	
	@GetMapping("/books")
	public List<Book> getbooks(){
		return repo.findAll();
	}
	
	@PostMapping("/books")
	public Book addbook(@RequestBody Map<String, String> body ) {
		String name = body.get("name");
		String author = body.get("author");
		String status = body.get("status");
		Book book = new Book(name,author,status);
		return repo.save(book);
		
	}
	
	@DeleteMapping("/books/{id}")
	public String deleteBookById(@PathVariable(value="id") Integer id){
		repo.deleteById(id);
		return "Book" + id + "is deleted";
	}
	@PutMapping("/books/{id}")
	public Book UpdateBook(@PathVariable(value="id") Integer id,@RequestBody Book body)  {
		 Book existingBook =repo.findById(id).orElse(null);
                if(existingBook!=null)
                {
		    existingBook.setName(body.getName());
		    existingBook.setAuthor(body.getAuthor());
		    existingBook.setStatus(body.getStatus());
		    return repo.save(existingBook);
                }
                else {
                	return null;
                }
	}

}
