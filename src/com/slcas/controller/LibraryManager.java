/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.slcas.controller;
import com.slcas.model.LibraryItem;
import com.slcas.model.UserAccount;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;

/**
 *
 * @author scj
 */

/**
 * The Brain of the SLCAS System.
 * Requirement 3: ArrayList, Queue, Stack, Array (Cache)
 */
public class LibraryManager {
    // Main storage for items
    private final ArrayList<LibraryItem> inventory;
    private final List<UserAccount> users;
    
    // Requirement 3: Fixed-size cache for "Most Frequently Accessed Items"
    private final LibraryItem[] quickCache;
    private int cachePointer = 0;
    private static final int CACHE_SIZE = 5;

    // Stack for undoing last admin operation
    private final Stack<LibraryItem> undoStack;
    
    // Queue for reservation/waitlist
    private final Queue<String> reservationQueue;

    public LibraryManager() {
        this.inventory = new ArrayList<>();
        this.users = new ArrayList<>();
        this.quickCache = new LibraryItem[CACHE_SIZE];
        this.undoStack = new Stack<>();
        this.reservationQueue = new LinkedList<>();
        
        // Add a default user for testing
        users.add(new UserAccount("U001", "Admin"));
    }

    // --- Basic Operations ---
    
    public List<UserAccount> getUsers() {
        return users;
    }

    public void addItem(LibraryItem item) {
        inventory.add(item);
        undoStack.push(item); // Push to stack for undo requirement
    }

    public void markRandomAsOverdue() {
        if (!inventory.isEmpty()) {
            inventory.get(0).setOverdue(true);
            users.get(0).addItem(inventory.get(0));
        }
    }

    public void addToCache(LibraryItem item) {
        if (item == null) return;
        quickCache[cachePointer] = item;
        cachePointer = (cachePointer + 1) % CACHE_SIZE;
    }

    public LibraryItem[] getCache() {
        return quickCache;
    }

    // --- Sorting Algorithms (Requirement 5) ---

    public void sortByTitle() {
        // Selection Sort (Requirement 5.1)
        int n = inventory.size();
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (inventory.get(j).getTitle().compareToIgnoreCase(inventory.get(minIndex).getTitle()) < 0) {
                    minIndex = j;
                }
            }
            LibraryItem temp = inventory.get(minIndex);
            inventory.set(minIndex, inventory.get(i));
            inventory.set(i, temp);
        }
    }

    public void sortByYear() {
        // Insertion Sort (Requirement 5.2)
        int n = inventory.size();
        for (int i = 1; i < n; ++i) {
            LibraryItem key = inventory.get(i);
            int j = i - 1;
            while (j >= 0 && inventory.get(j).getYear() > key.getYear()) {
                inventory.set(j + 1, inventory.get(j));
                j = j - 1;
            }
            inventory.set(j + 1, key);
        }
    }

    public void sortByAuthor() {
        // Merge Sort (Requirement 5.3 - Recommended)
        if (inventory.size() < 2) return;
        mergeSort(inventory, 0, inventory.size() - 1);
    }

    private void mergeSort(ArrayList<LibraryItem> list, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(list, left, mid);
            mergeSort(list, mid + 1, right);
            merge(list, left, mid, right);
        }
    }

    private void merge(ArrayList<LibraryItem> list, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        ArrayList<LibraryItem> L = new ArrayList<>(n1);
        ArrayList<LibraryItem> R = new ArrayList<>(n2);

        for (int i = 0; i < n1; ++i) L.add(list.get(left + i));
        for (int j = 0; j < n2; ++j) R.add(list.get(mid + 1 + j));

        int i = 0, j = 0;
        int k = left;
        while (i < n1 && j < n2) {
            if (L.get(i).getAuthor().compareToIgnoreCase(R.get(j).getAuthor()) <= 0) {
                list.set(k, L.get(i));
                i++;
            } else {
                list.set(k, R.get(j));
                j++;
            }
            k++;
        }
        while (i < n1) {
            list.set(k, L.get(i));
            i++;
            k++;
        }
        while (j < n2) {
            list.set(k, R.get(j));
            j++;
            k++;
        }
    }

    // --- Search Logic (Requirement 4) ---

    public LibraryItem search(String title, String type) {
        LibraryItem found = null;
        if ("Linear".equalsIgnoreCase(type)) {
            found = SearchEngine.linearSearch(inventory, title);
        } else {
            sortByTitle();
            int idx = SearchEngine.binarySearchRecursive(inventory, title, 0, inventory.size() - 1);
            if (idx != -1) found = inventory.get(idx);
        }
        if (found != null) addToCache(found);
        return found;
    }

    // --- Recursive Count (Requirement 6) ---
    public int countTotalResourcesRecursive(int index) {
        if (index >= inventory.size()) return 0;
        return 1 + countTotalResourcesRecursive(index + 1);
    }

    // --- Basic Queue Operations (Requirement 3) ---
    public void addToWaitlist(String customerName) {
        reservationQueue.add(customerName);
    }

    public String serveNextReservation() {
        if (reservationQueue.isEmpty()) return "No reservations pending.";
        return reservationQueue.poll();
    }

    public int getWaitlistSize() {
        return reservationQueue.size();
    }

    public void undoLastAdd() {
        if (!undoStack.isEmpty()) {
            LibraryItem lastItem = undoStack.pop();
            inventory.remove(lastItem);
        }
    }

    public ArrayList<LibraryItem> getAllItems() {
        return inventory;
    }
}

