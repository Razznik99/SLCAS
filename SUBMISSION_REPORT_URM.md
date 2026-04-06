# Smart Library Management System (SLMS) - Project Report

## 1. Description
The **Smart Library Management System (SLMS)** is a comprehensive desktop application designed to streamline library operations, including inventory management, resource tracking, and user interactions. Built with Java, the system adheres to strict Object-Oriented Programming (OOP) principles and integrates fundamental computer science concepts such as data structures and complex algorithms. The system allows administrators to manage books, journals, and magazines while providing users with efficient search and reservation capabilities.

## 2. Class Hierarchy (UML)

The following diagram illustrates the class hierarchy and relationships within the system.

```mermaid
classDiagram
    class Borrowable {
        <<interface>>
        +borrowItem()
        +returnItem()
        +isAvailable()
    }
    class LibraryItem {
        <<abstract>>
        -String id
        -String title
        -String author
        -int year
        -boolean isAvailable
        +getTitle()
        +getAuthor()
        +getYear()
    }
    class Book {
        -String isbn
        +getIsbn()
    }
    class Journal {
        -String volume
        +getVolume()
    }
    class Magazine {
        -int issueNumber
        +getIssueNumber()
    }
    class UserAccount {
        -String name
        -String email
        -List~String~ borrowingHistory
        +getName()
        +getBorrowingHistory()
    }
    class LibraryManager {
        -ArrayList~LibraryItem~ inventory
        -LibraryItem[] quickCache
        -Stack~LibraryItem~ undoStack
        -Queue~String~ reservationQueue
        +sortByTitle()
        +sortByYear()
        +sortByAuthor()
        +search(String title, String type)
        +countTotalResourcesRecursive(int index)
    }
    class SearchEngine {
        +linearSearch(List~LibraryItem~ items, String target)
        +binarySearchRecursive(List~LibraryItem~ items, String target, int low, int high)
    }
    class FileHandler {
        +saveData(List~LibraryItem~ inventory)
        +loadData()
    }

    Borrowable <|.. LibraryItem
    LibraryItem <|-- Book
    LibraryItem <|-- Journal
    LibraryItem <|-- Magazine
    LibraryManager o-- LibraryItem
    LibraryManager ..> SearchEngine
    LibraryManager ..> UserAccount
    LibraryManager ..> FileHandler
```

## 3. Features
- **Multi-Type Resource Management:** Supports Books, Journals, and Magazines, each with specific attributes.
- **Advanced Sorting:** Allows users to sort the library inventory by Title, Year of Publication, or Author.
- **Efficient Searching:** Implements both Linear and Binary search algorithms for quick resource retrieval.
- **Undo Functionality:** Admins can undo the last "Add Item" operation using a stack-based approach.
- **Waitlist/Reservation System:** A queue-based system to manage user reservations for popular items.
- **Resource Caching:** A fixed-size array stores the most recently accessed items for faster subsequent lookups.
- **Persistence:** All data is saved to and loaded from `library_data.txt` to ensure continuity across sessions.
- **Recursive Analytics:** Uses recursion to calculate the total number of resources in the inventory.

## 4. Data Structures Used
To optimize performance and meet specific functional requirements, the following data structures were employed:

1.  **`ArrayList<LibraryItem>`**: Used as the primary inventory storage. It provides dynamic resizing and efficient $O(1)$ access to items by index, which is crucial for the various sorting algorithms.
2.  **`LibraryItem[]` (Fixed-size Array)**: Implements a "Most Frequently Accessed" cache of size 5. This provides the fastest possible access ($O(1)$) to recently searched items without the overhead of dynamic collections.
3.  **`Stack<LibraryItem>`**: Power the "Undo" feature for administrative actions. By following the Last-In-First-Out (LIFO) principle, it allows the system to easily remove the most recently added item.
4.  **`Queue<String>`**: Manages the reservation waitlist using a First-In-First-Out (FIFO) approach, ensuring fairness for users waiting for resources.
5.  **`List<String>`**: Used within `UserAccount` to maintain a history of borrowed items.

## 5. Algorithms Chosen and Why

### 5.1 Sorting Algorithms
- **Selection Sort (by Title)**: Chosen for its simplicity and the fact that it performs a minimal number of swaps ($O(n)$), which is beneficial when dealing with objects in memory.
- **Insertion Sort (by Year)**: Highly efficient for small datasets and "nearly sorted" lists, which often occurs when adding new books to a chronologically ordered library.
- **Merge Sort (by Author)**: A Divide and Conquer algorithm selected for its guaranteed $O(n \log n)$ performance. It is used for the "Author" sort to handle larger volumes of data efficiently while maintaining stability (preserving the relative order of items with the same author).

### 5.2 Searching Algorithms
- **Linear Search**: Used for unsorted data or when searching for partial matches. It ensures a result can be found regardless of the current list order.
- **Recursive Binary Search**: Implemented to provide $O(\log n)$ search performance. The system automatically triggers a "Sort by Title" operation before execution to satisfy the binary search prerequisite (sorted data).

### 5.3 Recursion
- **Recursive Resource Counting**: Demonstrates the use of recursion to traverse the inventory. This approach reduces the need for explicit loop counters and provides a clean, functional implementation for base-case/recursive-step logic.

## 6. Challenges Faced
- **Synchronization of Data Structures**: Ensuring that the `ArrayList` inventory, the `quickCache` array, and the `undoStack` remained consistent after deletions or modifications required careful state management.
- **Binary Search Prerequisite**: Managing the state of the list (sorted vs. unsorted) before performing a binary search was a challenge. This was resolved by implementing a "Sort-on-Search" strategy where the `LibraryManager` ensures the list is sorted by title before calling the `SearchEngine`.
- **UI Responsiveness**: Integrating complex $O(n \log n)$ algorithms with the Swing-based GUI required ensuring that the UI remained responsive during heavy computations, which was managed through efficient algorithm selection.
- **Data Persistence Mapping**: Serializing different object types (Book, Journal, Magazine) into a single flat file and correctly reconstructing them with their specific attributes (ISBN vs. Volume vs. Issue Number) required a robust parsing logic in the `FileHandler`.
