package com.turkcel.library.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @GetMapping("/borrows")
    public String borrow_istatistic(){
        return "ödünç alınan kitaplar";
    }

    @GetMapping("/stats")
    public String statistic(){
        return "toplam kitap:200, aktif öğrenci:25, \n" +
                "ödünçte olan kitap sayısı:45";
    }
}
