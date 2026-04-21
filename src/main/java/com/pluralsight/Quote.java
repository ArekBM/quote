package com.pluralsight;

public class Quote {
    public String text;
    // body of the quote
    public int date;
    // date of the quote given
    public String author;
    // Author of the quote
    public String category;
    // Category of quote

    public Quote(String text, int date, String author, String category){
        this.text = text;
        this.date = date;
        this.author = author;
        this.category = category;
    }

    public String  getText() {
        return text;
    }

    public int getDate() {
        return date;
    }
    //test
    public String getAuthor() {
        return author;
    }

    public String getCategory() {
        return category;
    }

    @Override
    public String toString(){
        return "Quote: " + text + "| Date: " + date + "| Author: " + author + "| Category: " + category;
    }


}
