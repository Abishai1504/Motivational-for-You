package com.motivation_app.project.repository;

import com.motivation_app.project.model.Quote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 * QuoteRepository - Handles database operations for quotes
 * Extends JpaRepository for basic CRUD operations
 */
@Repository
public interface QuoteRepository extends JpaRepository<Quote, Long> {
    
    // Custom method to get a random quote
    @Query(value = "SELECT * FROM quotes ORDER BY RAND() LIMIT 1", nativeQuery = true)
    Quote findRandomQuote();
}
