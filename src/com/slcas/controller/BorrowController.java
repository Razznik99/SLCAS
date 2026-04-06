package com.slcas.controller;

import com.slcas.model.LibraryItem;
import com.slcas.model.UserAccount;

/**
 * Requirement 2: BorrowController for managing workflows
 */
public class BorrowController {
    
    public static boolean processBorrow(LibraryItem item, UserAccount user) {
        if (item.isAvailable()) {
            item.borrowItem(user.getUserId());
            user.addHistory(item.getTitle());
            return true;
        }
        return false;
    }

    public static void processReturn(LibraryItem item) {
        item.returnItem();
    }
}
