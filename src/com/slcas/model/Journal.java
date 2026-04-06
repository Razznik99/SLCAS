/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.slcas.model;

/**
 *
 * @author otito
 */
    
public class Journal extends LibraryItem {
    private final String volume; // Unique to Journals

    public Journal(String id, String title, String author, int year, String volume) {
        super(id, title, author, year);
        this.volume = volume;
    }

    public String getVolume() { return volume; }

    @Override
    public String getItemType() {
        return "Journal";
    }
}

