/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.slcas.utils;

/**
 *
 * @author scj
 */
import com.slcas.model.*;
import java.io.*;
import java.util.ArrayList;

public class FileHandler {
    private static final String FILE_NAME = "library_data.txt";

    // Requirement 10: Save data to a text file
    public static void saveToFile(ArrayList<LibraryItem> items) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (LibraryItem item : items) {
                // We save the type first so we know how to "rebuild" it later
                String line = item.getItemType() + "," +
                             item.getId() + "," +
                             item.getTitle() + "," +
                             item.getAuthor() + "," +
                             item.getYear();
                
                // Add specific fields based on type
                if (item instanceof Book) {
                    line += "," + ((Book) item).getIsbn();
                } else if (item instanceof Magazine) {
                    line += "," + ((Magazine) item).getIssueNumber();
                } else if (item instanceof Journal) {
                    line += "," + ((Journal) item).getVolume();
                }
                
                writer.println(line);
            }
        } catch (IOException e) {
            System.err.println("Error saving to file: " + e.getMessage());
        }
    }

    // Requirement 10: Load data from the file
    public static ArrayList<LibraryItem> loadFromFile() {
        ArrayList<LibraryItem> items = new ArrayList<>();
        File file = new File(FILE_NAME);
        
        if (!file.exists()) return items; // Return empty list if no file yet

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length < 6) continue;
                String type = parts[0];
                String id = parts[1];
                String title = parts[2];
                String author = parts[3];
                int year = Integer.parseInt(parts[4]);
                String extra = parts[5];

                // "Rebuild" the specific object based on the saved type
                if (type.equals("Book")) {
                    items.add(new Book(id, title, author, year, extra));
                } else if (type.equals("Magazine")) {
                    items.add(new Magazine(id, title, author, year, Integer.parseInt(extra)));
                } else if (type.equals("Journal")) {
                    items.add(new Journal(id, title, author, year, extra));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error loading file: " + e.getMessage());
        }
        return items;
    }
}
