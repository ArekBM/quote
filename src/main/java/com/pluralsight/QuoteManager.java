package com.pluralsight;

import java.util.ArrayList;

public class QuoteManager {

    private ArrayList<Quote> quotes;

    public QuoteManager() {
        quotes = new ArrayList<>();
        loadQuotes();
    }

    private void loadQuotes() {
        quotes.add(new Quote(
                "The only thing we have to fear is fear itself.",
                1933,
                "Franklin D. Roosevelt",
                "Wisdom"
        ));

        quotes.add(new Quote(
                "Brevity is the soul of wit",
                1602,
                "William Shakespear",
                "Literature"
        ));

        quotes.add(new Quote(
                "Stay hungry, stay foolish",
                2005,
                "Steve Jobs",
                "Motivation"
        ));

        quotes.add(new Quote(
                "Heal the world, make it a better place.",
                1992,
                "Michael Jackson",
                "Motivation"
        ));

        quotes.add(new Quote(
                "The only way to do great work is to love what you do.",
                2005,
                "Steve Jobs",
                "Motivation"
        ));

        quotes.add(new Quote(
                "Innovation distinguishes between a leader and a follower.",
                2001,
                "Steve Jobs",
                "Technology"
        ));
    }

    public ArrayList<Quote> getQuotes() {
        return quotes;
    }

    public void printAllQuotes() {
        for (Quote q : quotes) {
            System.out.println(q);
        }
    }
}