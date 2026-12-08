# Library Management System

A console-based **Library Management System** written in Java. Built using parallel arrays and procedural control flow, this application allows users to manage a fixed-capacity library inventory, track borrowing status, search records, and modify book details through an interactive terminal menu.

---

## Features

- **Dynamic Capacity Setup:** Initializes library storage at runtime based on the total number of books specified by the user.
- **Book Management:**
  - **Add Book:** Stores book title, description, and availability status (`Available` by default) while checking against maximum library capacity.
  - **Edit Book Details:** Update either the title or description of an existing book by its 1-based Book ID.
  - **Delete Book:** Removes a book by ID and shifts subsequent array elements left to maintain contiguous indexing.
- **Borrowing & Returning:**
  - **Issue Book:** Marks an available book as issued/borrowed (`true`).
  - **Return Book:** Restores a borrowed book back to available status (`false`).
- **Search & Display:**
  - **Search by ID:** Direct $O(1)$ lookup using 1-based indexing.
  - **Search by Title:** Linear scan matching exact book titles and displaying availability.
  - **View All Books:** Lists all stored books along with their IDs, descriptions, and current availability status.

---

## Data Representation

Instead of custom objects, the system uses three synchronized **parallel arrays** indexed from `0` to `book_count - 1` (displayed to users as 1-based IDs `1` through `book_count`):

| Array | Type | Purpose |
| :--- | :--- | :--- |
| `book_title` | `String[]` | Stores the title of each book. |
| `book_description` | `String[]` | Stores a brief summary or description of each book. |
| `book_issued` | `boolean[]` | Tracks borrowing status (`false` = Available, `true` = Issued). |

---

## Getting Started

### Prerequisites
- Java Development Kit (**JDK 8** or higher)

### Compilation & Execution

1. Save the source file as `Programming.java` inside a folder named `programming` (matching `package programming;`).
2. Open a terminal in the parent directory of `programming` and compile:
   ```bash
   javac programming/Programming.java
