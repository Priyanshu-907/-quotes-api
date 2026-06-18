package com.example.quotes_api;

public class Quote {
    private int id;
    private String text;
    private String author;

    public  Quote(int id,String text,String author){
        this.author=author;
        this.id=id;
        this.text=text;
    }
    public int getId(){
        return id;
    }
    public String getText(){
        return text;
    }
    public String getAuthor(){
        return author;
    }

}
