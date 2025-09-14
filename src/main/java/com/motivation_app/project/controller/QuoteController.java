package com.motivation_app.project.controller;

import com.motivation_app.project.model.Quote;
import com.motivation_app.project.service.QuoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * QuoteController - REST API endpoints for the frontend
 * Handles HTTP requests and responses
 */
@RestController
@RequestMapping("/api/quotes")
@CrossOrigin(origins = "*") // Allow frontend to connect
public class QuoteController {
    
    @Autowired
    private QuoteService quoteService;
    
    /**
     * GET /api/quotes - Get all quotes
     */
    @GetMapping
    public ResponseEntity<List<Quote>> getAllQuotes() {
        List<Quote> quotes = quoteService.getAllQuotes();
        return ResponseEntity.ok(quotes);
    }
    
    /**
     * GET /api/quotes/random - Get a random quote
     */
    @GetMapping("/random")
    public ResponseEntity<Quote> getRandomQuote() {
        Quote randomQuote = quoteService.getRandomQuote();
        return ResponseEntity.ok(randomQuote);
    }
    
    /**
     * POST /api/quotes - Add a new quote
     */
    @PostMapping
    public ResponseEntity<Quote> addQuote(@RequestBody Quote quote) {
        Quote savedQuote = quoteService.addQuote(quote);
        return ResponseEntity.ok(savedQuote);
    }
    
    /**
     * GET /api/quotes/stats - Get statistics
     */
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        Map<String, Object> stats = Map.of(
            "totalQuotes", quoteService.getQuoteCount(),
            "status", "active"
        );
        return ResponseEntity.ok(stats);
    }
}
