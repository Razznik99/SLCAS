package com.slcas.controller;

import com.slcas.model.LibraryItem;
import java.util.List;

/**
 * Requirement 2 & 4: SearchEngine implementing various search algorithms
 */
public class SearchEngine {

    // 4.1: Linear search
    public static LibraryItem linearSearch(List<LibraryItem> items, String targetTitle) {
        for (LibraryItem item : items) {
            if (item.getTitle().equalsIgnoreCase(targetTitle)) {
                return item;
            }
        }
        return null;
    }
    
    public static LibraryItem searchByAuthor(List<LibraryItem> items, String author) {
        for (LibraryItem item : items) {
            if (item.getAuthor().equalsIgnoreCase(author)) {
                return item;
            }
        }
        return null;
    }

    public static LibraryItem searchByType(List<LibraryItem> items, String type) {
        for (LibraryItem item : items) {
            if (item.getItemType().equalsIgnoreCase(type)) {
                return item;
            }
        }
        return null;
    }

    // 4.2 & 4.3: Binary Search (Iterative & Recursive)
    // Assumes items are sorted by title
    public static int binarySearchRecursive(List<LibraryItem> items, String targetTitle, int low, int high) {
        if (low > high) {
            return -1;
        }

        int mid = low + (high - low) / 2;
        String midTitle = items.get(mid).getTitle();

        if (midTitle.equalsIgnoreCase(targetTitle)) {
            return mid;
        }

        if (midTitle.compareToIgnoreCase(targetTitle) > 0) {
            return binarySearchRecursive(items, targetTitle, low, mid - 1);
        }

        return binarySearchRecursive(items, targetTitle, mid + 1, high);
    }
}
