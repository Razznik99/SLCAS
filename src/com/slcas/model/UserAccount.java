package com.slcas.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Requirement 1: UserAccount class with borrowing history
 */
public class UserAccount {
    private String userId;
    private String name;
    private List<String> borrowingHistory;
    private List<LibraryItem> borrowedItems;

    public UserAccount(String userId, String name) {
        this.userId = userId;
        this.name = name;
        this.borrowingHistory = new ArrayList<>();
        this.borrowedItems = new ArrayList<>();
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public List<String> getBorrowingHistory() {
        return borrowingHistory;
    }

    public List<LibraryItem> getBorrowedItems() {
        return borrowedItems;
    }

    public void addHistory(String itemTitle) {
        borrowingHistory.add(itemTitle);
    }
    
    public void addItem(LibraryItem item) {
        borrowedItems.add(item);
    }
    
    public void removeItem(LibraryItem item) {
        borrowedItems.remove(item);
    }
}
