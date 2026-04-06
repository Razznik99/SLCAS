# SLCAS - Smart Library Circulation & Automation System

A comprehensive university library management application designed to automate the process of borrowing, returning, and tracking library resources.

## 📌 Project Overview
The **Smart Library Circulation & Automation System (SLCAS)** is a Java-based desktop application that handles various library items including books, magazines, and journals. It features an interactive GUI dashboard and demonstrates advanced object-oriented design, efficient data structures, and fundamental algorithms.

## ✨ Core Features
- **Library Inventory Management:** Add, search, and sort library items (Books, Magazines, Journals).
- **Borrowing & Returning Workflow:** Track item availability and update user borrowing history.
- **Reservation System:** A FIFO waitlist for currently unavailable items.
- **Advanced Search & Sort:** 
  - **Sorting:** Selection Sort (Title), Insertion Sort (Year), and Merge Sort (Author).
  - **Searching:** Linear Search (General) and Recursive Binary Search (Title).
- **Administrative Tools:** Undo functionality for accidental additions/deletions using a Stack.
- **Data Persistence:** Automatic saving and loading of library data from `library_data.txt`.
- **GUI Dashboard:** Tabbed interface with custom cell renderers (color-coded status).
- **Automated Reminders:** Built-in timer for overdue item alerts.

## 🏗️ Technical Architecture

### Class Hierarchy (OOP)
- **Interface:** `Borrowable`
- **Abstract Class:** `LibraryItem` (Implements `Borrowable`)
  - **Subclasses:** `Book`, `Magazine`, `Journal`
- **Controller:** `LibraryManager`, `SearchEngine`, `BorrowController`
- **GUI:** `MainWindow` (Swing-based)

### Data Structures
| Structure | Usage |
| :--- | :--- |
| **ArrayList** | Primary inventory storage. |
| **Queue (LinkedList)** | Reservation waitlist (FIFO). |
| **Stack** | Administrative Undo feature (LIFO). |
| **Array** | High-speed cache for frequently accessed items. |
| **HashMap** | Category-based report generation. |

## 🚀 Getting Started

### Prerequisites
- JDK 8 or higher
- NetBeans IDE (optional, for `.form` file editing)
- Ant (for building via `build.xml`)

### Installation & Run
1. Clone the repository:
   ```bash
   git clone https://github.com/Razznik99/SLCAS.git
   ```
2. Navigate to the project directory:
   ```bash
   cd SLCAS
   ```
3. Compile and run:
   ```bash
   # If using Ant
   ant run
   
   # Or via java command (after compilation)
   java -cp build/classes smartlibrarysystem.SmartLibrarySystem
   ```

## 🛠️ Usage
- **View Inventory:** Browse items with color-coded availability.
- **Manage Items:** Use the "Add Item" tab with automatic ID generation.
- **Search/Sort:** Quickly find items using various algorithms from the dashboard.
- **Undo:** Revert the last administrative action if necessary.

## 📝 License
This project was developed for the **COS 202 - Object-Oriented Programming & Data Structures** course.
