package com.example.quotes_api;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuoteService {

    private List<Quote> quotes = new ArrayList<>();
    public QuoteService() {
        quotes.add(new Quote(1, "asd", "priyanshu"));
        quotes.add(new Quote(2, "addd", "priya"));
        quotes.add(new Quote(3, "khh", "kashh"));
    }

    public List<Quote> getAllQuotes(){
       return quotes;
    }
    public Optional<Quote> getQuoteById(int id){
       return  quotes.stream().filter(quote ->(quote.getId()==id)).findFirst();
    }
}
