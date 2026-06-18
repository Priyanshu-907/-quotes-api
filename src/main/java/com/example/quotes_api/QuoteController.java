package com.example.quotes_api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/quotes")
public class QuoteController {

   private final QuoteService quoteService;

    // 2. constructor injecting QuoteService
   public  QuoteController(QuoteService quoteService){
          this.quoteService=quoteService;
  }
    // 3. GET /quotes → returns List<Quote>
    @GetMapping
    public List<Quote> getQuotes(){
       return quoteService.getAllQuotes();
    }

    // 4. GET /quotes/{id} → returns one quote or 404
    @GetMapping("/{id}")
    public ResponseEntity<Quote> getById(@PathVariable  int id){
       return quoteService.getQuoteById(id).
               map(ResponseEntity::ok)
               .orElse(ResponseEntity.notFound().build());
    }
    }
