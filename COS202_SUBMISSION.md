# COS 202: Smart Library Circulation & Automation System (SLCAS)
## Submission Report

**Student Name:** [Your Name]
**Student ID:** [Your ID]
**Course:** COS 202 - Object-Oriented Programming & Data Structures
**Date:** Monday, April 6, 2026

---

### 1. Project Description
The Smart Library Circulation & Automation System (SLCAS) is a comprehensive university library management application designed to automate the process of borrowing, returning, and tracking library resources. The system handles various types of library items including books, magazines, and journals, and provides an interactive GUI dashboard for both users and administrators. It demonstrates advanced object-oriented design, efficient data structure usage, and the implementation of fundamental sorting and searching algorithms.

### 2. Core Features
- **Library Inventory Management:** Add, search, and sort library items (Books, Magazines, Journals).
- **Borrowing & Returning Workflow:** Track item availability and update user borrowing history.
- **Reservation System:** A waitlist for users when items are currently unavailable.
- **Advanced Search & Sort:** Multiple algorithms for efficient data retrieval.
- **Data Persistence:** Save and load library data from local text files.
- **Administrative Tools:** Undo functionality for accidental deletions or additions using a Stack.
- **GUI Dashboard:** Tabbed panels for inventory view, item management, administrative tasks, and reservations.
- **Automated Reminders:** A built-in timer that alerts users to check for overdue items.

### 3. Class Hierarchy & OOP Design (UML)
The project utilizes a robust class hierarchy with a focus on polymorphism and encapsulation.

```text
Interface: Borrowable
(methods: borrowItem, returnItem, isAvailable)
      ^
      | (implements)
Abstract Class: LibraryItem
(fields: id, title, author, year, isAvailable, borrowCount, isOverdue)
      |
      +--- Subclass: Book (field: isbn)
      +--- Subclass: Magazine (field: issueNumber)
      +--- Subclass: Journal (field: volume)

Composition:
LibraryManager
  - inventory: ArrayList<LibraryItem>
  - users: List<UserAccount>
  - undoStack: Stack<LibraryItem>
  - reservationQueue: Queue<String>
  - quickCache: Array (fixed-size)

UserAccount
  - borrowingHistory: List<String>
  - borrowedItems: List<LibraryItem>
```

### 4. Data Structures Used
| Data Structure | Purpose |
| :--- | :--- |
| **ArrayList** | Used as the main inventory storage for dynamic resizing and fast access. |
| **Queue (LinkedList)** | Implements the reservation waitlist (First-In, First-Out). |
| **Stack** | Used to implement the "Undo" feature for administrative actions (Last-In, First-Out). |
| **Array (Fixed-Size)** | Implements a high-speed cache for the "Most Frequently Accessed Items." |
| **HashMap** | Used in report generation to efficiently count items by category. |

### 5. Algorithms Chosen and Why
- **Sorting Algorithms:**
  - **Selection Sort:** Used for sorting by Title. Chosen for its simplicity and constant space complexity.
  - **Insertion Sort:** Used for sorting by Year. Efficient for small datasets or nearly sorted data.
  - **Merge Sort:** Used for sorting by Author. Chosen for its stable O(n log n) performance, which is ideal for larger library collections.
- **Search Algorithms:**
  - **Linear Search:** Used for general searches and when the data is unsorted (e.g., search by author or type).
  - **Binary Search (Recursive):** Used for searching by Title. This algorithm provides O(log n) efficiency, making it very fast for large, sorted datasets.
- **Recursive Algorithm:**
  - **Total Resource Count:** A recursive function that traverses the inventory to count items, demonstrating the power of recursive thinking in data traversal.
  - **Binary Search:** Implemented recursively to satisfy the requirement for advanced recursive components.

### 6. Advanced GUI Techniques
- **Custom Cell Renderers:** The inventory table uses a custom renderer to color-code the "Status" column (Green for Available, Red for Borrowed).
- **Layout Management:** Utilizes `GridBagLayout` for precise component positioning in the "Add Item" panel.
- **Event-Driven Logic:** Responds to button clicks, menu selections, and timer-based notifications.
- **Shortcuts & Mnemonics:** Mnemonics (e.g., Alt+A for Add) were added for accessibility.
- **Input Validation:** Try-catch blocks ensure that only valid numeric data can be entered for years and issue numbers.

### 7. Challenges Faced
- **Polymorphic Data Handling:** One of the main challenges was managing the specific fields of `Book`, `Magazine`, and `Journal` while treating them all as `LibraryItem` in the main inventory. This was solved using an abstract method `getItemType()` and careful use of the `instanceof` operator.
- **Data Persistence:** Ensuring that the specific subclass type (Book/Magazine/Journal) was preserved during save/load operations required a structured text format that could be parsed and reconstructed correctly.
- **Binary Search Requirements:** Implementing Binary Search required ensuring the inventory was always sorted by the search key (Title) before the search operation began, which was solved by calling `sortByTitle()` internally within the search function.

### 8. Core Functional Code Snippets

#### 8.1 Object-Oriented Design (Polymorphism)
```java
// LibraryItem.java - Abstract class implementing Borrowable interface
public abstract class LibraryItem implements Borrowable {
    private final String id, title, author;
    private boolean isAvailable;
    // ... fields and constructors ...

    @Override
    public void borrowItem(String userId) {
        this.isAvailable = false;
        this.borrowCount++;
    }

    public abstract String getItemType(); // Implemented by Book, Magazine, Journal
}
```

#### 8.2 Recursive Algorithms
```java
// LibraryManager.java - Recursive resource count
public int countTotalResourcesRecursive(int index) {
    if (index >= inventory.size()) return 0;
    return 1 + countTotalResourcesRecursive(index + 1);
}

// SearchEngine.java - Recursive Binary Search
public static int binarySearchRecursive(List<LibraryItem> items, String targetTitle, int low, int high) {
    if (low > high) return -1;
    int mid = low + (high - low) / 2;
    String midTitle = items.get(mid).getTitle();

    if (midTitle.equalsIgnoreCase(targetTitle)) return mid;
    if (midTitle.compareToIgnoreCase(targetTitle) > 0)
        return binarySearchRecursive(items, targetTitle, low, mid - 1);
    return binarySearchRecursive(items, targetTitle, mid + 1, high);
}
```

#### 8.3 Sorting Implementation (Merge Sort)
```java
// LibraryManager.java - Merge Sort for Authors
private void mergeSort(ArrayList<LibraryItem> list, int left, int right) {
    if (left < right) {
        int mid = left + (right - left) / 2;
        mergeSort(list, left, mid);
        mergeSort(list, mid + 1, right);
        merge(list, left, mid, right);
    }
}
```

#### 8.4 Data Structures (Stack for Undo & Queue for Waitlist)
```java
// LibraryManager.java
private final Stack<LibraryItem> undoStack = new Stack<>();
private final Queue<String> reservationQueue = new LinkedList<>();

public void undoLastAdd() {
    if (!undoStack.isEmpty()) {
        LibraryItem lastItem = undoStack.pop();
        inventory.remove(lastItem);
    }
}
```

### 9. Conclusion
The SLCAS project successfully integrates advanced Java concepts to create a functional and robust library management tool. The use of diverse data structures and student-implemented algorithms demonstrates a deep understanding of software engineering principles and efficient computation.

---

### GUI Screenshots (Placeholders)
*Note: In a live environment, screenshots of the following tabs should be inserted here:*
1. **View Inventory Tab:** Showing the color-coded table and sorting options.
2. **Add Item Tab:** Showing the GridBagLayout form and Auto-ID generator.
3. **Admin Tab:** Showing the search interface and report generation.
4. **Reservations Tab:** Showing the waitlist queue management.
