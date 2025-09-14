package com.motivation_app.data;

import com.motivation_app.project.model.Quote;
import com.motivation_app.project.repository.QuoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * QuoteDataLoader - Preloads sample quotes into database at startup
 * Only runs if database is empty
 */
@Component
public class QuoteDataLoader implements CommandLineRunner {
    
    @Autowired
    private QuoteRepository quoteRepository;
    
    @Override
    public void run(String... args) throws Exception {
        // Only load data if database is empty
        if (quoteRepository.count() == 0) {
            loadSampleQuotes();
            System.out.println("✅ Sample quotes loaded into database!");
        } else {
            System.out.println("📚 Database already contains quotes. Skipping data load.");
        }
    }
    
    private void loadSampleQuotes() {
        Quote[] sampleQuotes = {
            new Quote("The only way to do great work is to love what you do.", "Steve Jobs"),
            new Quote("Innovation distinguishes between a leader and a follower.", "Steve Jobs"),
            new Quote("Life is what happens to you while you're busy making other plans.", "John Lennon"),
            new Quote("The future belongs to those who believe in the beauty of their dreams.", "Eleanor Roosevelt"),
            new Quote("It is during our darkest moments that we must focus to see the light.", "Aristotle"),
            new Quote("Success is not final, failure is not fatal: it is the courage to continue that counts.", "Winston Churchill"),
            new Quote("The way to get started is to quit talking and begin doing.", "Walt Disney"),
            new Quote("Don't let yesterday take up too much of today.", "Will Rogers"),
            new Quote("You learn more from failure than from success.", "Unknown"),
            new Quote("If you are working on something exciting that you really care about, you don't have to be pushed.", "Steve Jobs")
        };
        
        for (Quote quote : sampleQuotes) {
            quoteRepository.save(quote);
        }
    }
}
