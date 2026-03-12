package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class LibraryController {

	List<Book> books = new ArrayList<>();

	@GetMapping("/welcome")
	public String welcome() {
		return "Welcome to Online Library";
	}

	@GetMapping("/count")
	public int count() {
		return books.size();
	}

	@GetMapping("/price")
	public double price() {
		return 399.99;
	}

	@GetMapping("/books")
	public List<String> getBooks() {
		return Arrays.asList("Java", "Spring Boot", "Python", "Data Structures");
	}

	@GetMapping("/books/{id}")
	public String getBookById(@PathVariable int id) {
		return "Book details for ID: " + id;
	}

	@GetMapping("/search")
	public String searchBook(@RequestParam String title) {
		return "Searching for book: " + title;
	}

	@GetMapping("/author/{name}")
	public String author(@PathVariable String name) {
		return "Author Name: " + name;
	}

	@PostMapping("/addbook")
	public String addBook(@RequestBody Book book) {
		books.add(book);
		return "Book added successfully";
	}

	@GetMapping("/viewbooks")
	public List<Book> viewBooks() {
		return books;
	}
}