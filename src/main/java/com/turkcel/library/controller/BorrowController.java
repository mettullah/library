package com.turkcel.library.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/borrow")
public class BorrowController {

    // öğrenci kitap ödünç alma
    @PostMapping("/{bookId}")
    public String borrow(@PathVariable int bookId){
        return "kitap id: "+bookId+" kitap ödünç alındı";
    }

    // öğrencinin ödünç aldığı kitap listesi

    @GetMapping("/me")
    public String list(){
        return "öğrencinin ödünç aldığı kitaplar";
    }

    // Kitap iade etme
    @PostMapping("/{bookId}/return")
    public String restitute(@PathVariable int bookId){
        return "iade edilen kitap id: "+ bookId;
    }



}