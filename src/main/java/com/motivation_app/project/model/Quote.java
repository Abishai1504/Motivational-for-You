package com.motivation_app.project.model;

import jakarta.persistence.*;

/**
 * Quote Entity - Represents a motivational quote in the database
 * Fields: id, text, author
 */
@Entity
@Table(name = "quotes")
public class Quote {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(length = 1000, nullable = false)
    private String text;
    
    @Column(length = 100, nullable = false)
    private String author;
    
    // Default constructor (required by JPA)
    public Quote() {}
    
    // Constructor with parameters
    public Quote(String text, String author) {
        this.text = text;
        this.author = author;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    
    @Override
    public String toString() {
        return "Quote{id=" + id + ", text='" + text + "', author='" + author + "'}";
    }
}
