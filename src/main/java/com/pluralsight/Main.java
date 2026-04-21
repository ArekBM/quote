package com.pluralsight;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Quote myQuote = new Quote("...We care only about a meeting of the eyes, a glimpse of\n" +
                "bare flesh, the caressing tones of a loved voice, joy, love, light, the\n" +
                "orientation of a house plant, the shade of a paint stroke, the arrangement of\n" +
                "hair.", 20009, "David Eagleman", "Book");

        System.out.println(myQuote);


        QuoteManager manager = new QuoteManager();
        manager.printAllQuotes();

    }
};
