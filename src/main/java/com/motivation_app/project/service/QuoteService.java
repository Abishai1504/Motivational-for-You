package com.motivation_app.project.service;

import com.motivation_app.project.model.Quote;
import com.motivation_app.project.repository.QuoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

/**
 * QuoteService - Business logic layer
 * Handles operations between Controller and Repository
 */
@Service
public class QuoteService {
    
    @Autowired
    private QuoteRepository quoteRepository;
    
    // Hardcoded quotes for Stage 1 (when database is not connected)
    private List<Quote> hardcodedQuotes = List.of(
        new Quote("The only way to do great work is to love what you do.", "Steve Jobs"),
        new Quote("Innovation distinguishes between a leader and a follower.", "Steve Jobs"),
        new Quote("Life is what happens to you while you're busy making other plans.", "John Lennon"),
        new Quote("The future belongs to those who believe in the beauty of their dreams.", "Eleanor Roosevelt"),
        new Quote("It is during our darkest moments that we must focus to see the light.", "Aristotle")
    );
    
    /**
     * Get all quotes
     * Returns hardcoded quotes if database is empty, otherwise returns from DB
     */
    public List<Quote> getAllQuotes() {
        List<Quote> dbQuotes = quoteRepository.findAll();
        return dbQuotes.isEmpty() ? hardcodedQuotes : dbQuotes;
    }
    
    /**
     * Get a random quote
     */
    public Quote getRandomQuote() {
        List<Quote> quotes = getAllQuotes();
        Random random = new Random();
        return quotes.get(random.nextInt(quotes.size()));
    }
    
    /**
     * Add a new quote to the database
     */
    public Quote addQuote(Quote quote) {
        return quoteRepository.save(quote);
    }
    
    /**
     * Get total count of quotes
     */
    public long getQuoteCount() {
        return Math.max(quoteRepository.count(), hardcodedQuotes.size());
    }
}