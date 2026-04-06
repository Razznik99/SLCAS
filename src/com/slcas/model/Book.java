/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.slcas.model;

/**
 *
 * @author scj
 */

// 'extends' means Book inherits ID, Title, Author, and Year from LibraryItem
public class Book extends LibraryItem {
    private final String isbn; // Unique to Books

    public Book(String id, String title, String author, int year, String isbn) {
        // 'super' passes the common data to the LibraryItem constructor
        super(id, title, author, year);
        this.isbn = isbn;
    }

    public String getIsbn() { return isbn; }

    @Override
    public String getItemType() {
        return "Book";
    }
}

