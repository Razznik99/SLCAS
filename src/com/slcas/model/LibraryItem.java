/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.slcas.model;

/**
 *
 * @author scj
 */


public abstract class LibraryItem implements Borrowable {
    // 1. FIELDS - At the very top
  
    private final String id;
    private final String title;
    private final String author;
    private int year;
    private boolean isAvailable; 
    private int borrowCount;
    private boolean isOverdue;

    // 2. CONSTRUCTOR
    public LibraryItem(String id, String title, String author, int year) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
        this.isAvailable = true;
        this.borrowCount = 0;
        this.isOverdue = false;
    }

    // 3. GETTERS - Below the constructor

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }
    public int getBorrowCount() { return borrowCount; }
    public boolean isOverdue() { return isOverdue; }

    // 4. INTERFACE METHODS
    @Override
    public void borrowItem(String userId) {
        this.isAvailable = false;
        this.borrowCount++;
    }

    @Override
    public void returnItem() {
        this.isAvailable = true;
        this.isOverdue = false;
    }

    @Override
    public boolean isAvailable() {
        return isAvailable;
    }

    // Requirement 9: Setter to allow borrowing/returning
    public void setAvailable(boolean available) {
        this.isAvailable = available;
        if (!available) this.borrowCount++;
    }

    public void setOverdue(boolean overdue) {
        this.isOverdue = overdue;
    }


    public abstract String getItemType(); 
}