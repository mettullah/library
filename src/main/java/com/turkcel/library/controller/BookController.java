package com.turkcel.library.controller;

import com.turkcel.library.entity.Book;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@RestController
@RequestMapping("/api/books")
public class BookController
{
    public static List<Book> books = new ArrayList<>();

    // Kitap Listeleme
    @GetMapping("/listele")
    public List<Book> getAll(){
        return BookController.books;
    }

    // kitap filtrele
    @GetMapping
    public String getfilter(@RequestParam String bookName,@RequestParam String author){
        return "kitap ismi: "+bookName+" yazarı: "+author;
    }

    // Kitap Ekleme
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Book addBook(@RequestBody Book book){
        Random random = new Random();
        book.setBookId(random.nextInt(1000));
        books.add(book);
        return book;
    }

    // Kitap Güncelle
    @PatchMapping("/{id}")
    public Book update(@PathVariable int bookId, @RequestBody Book updateBook){
        for (Book b: BookController.books){
            if (b.getBookId()== bookId){
                if (b.getBookName() != null) b.setBookName(updateBook.getBookName());
                if (b.getAuthor() != null) b.setAuthor(updateBook.getAuthor());
                return b;
            }
        }
        return null;
    }

    // id ye göre kitap getirme
    @GetMapping("/{id}")
    public Book getById(@PathVariable int bookId){
        return BookController.books.stream()
                .filter(book -> book.getBookId()==bookId)
                .findFirst().orElse(null);
    }

    // id ye göre kitap silme
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int bookId){
        BookController.books.removeIf(b -> b.getBookId()==bookId);
    }

}
