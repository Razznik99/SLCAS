package com.slcas.utils;

import com.slcas.model.LibraryItem;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

/**
 * Requirement: Generate simple reports
 */
public class ReportGenerator {

    public static String generateCategoryReport(List<LibraryItem> items) {
        Map<String, Integer> counts = new HashMap<>();
        for (LibraryItem item : items) {
            counts.put(item.getItemType(), counts.getOrDefault(item.getItemType(), 0) + 1);
        }

        StringBuilder sb = new StringBuilder("Category Distribution:\n");
        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            sb.append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }
        return sb.toString();
    }

    public static String generateMostBorrowedReport(List<LibraryItem> items) {
        if (items.isEmpty()) return "No items in library.";
        
        LibraryItem mostBorrowed = items.get(0);
        for (LibraryItem item : items) {
            if (item.getBorrowCount() > mostBorrowed.getBorrowCount()) {
                mostBorrowed = item;
            }
        }
        
        return "Most Borrowed Item:\n" + mostBorrowed.getTitle() + 
               " (" + mostBorrowed.getItemType() + ") - Borrowed " + 
               mostBorrowed.getBorrowCount() + " times.";
    }

    public static String generateOverdueReport(List<com.slcas.model.UserAccount> users) {
        StringBuilder sb = new StringBuilder("Users with Overdue Items:\n");
        boolean found = false;
        for (com.slcas.model.UserAccount user : users) {
            for (LibraryItem item : user.getBorrowedItems()) {
                if (item.isOverdue()) {
                    sb.append("- ").append(user.getName()).append(": ").append(item.getTitle()).append("\n");
                    found = true;
                }
            }
        }
        if (!found) return "No users have overdue items.";
        return sb.toString();
    }
}
