OOP Library System

A simple console-based Library Lending System built in Java to practice core Object-Oriented Programming concepts.

What this project does

This program lets a library manage a catalog of items (Books, Magazines, and DVDs), register members, and handle borrowing and returning items through a simple text menu.


Add new items (Book, Magazine, or DVD) to the catalog
Add new members
Borrow an item for a member
Return an item from a member
List all items in the catalog
Print a report showing total items, currently borrowed items, and item counts by type


Each item type has its own loan period:


Book: 21 days
Magazine: 7 days
DVD: 3 days


The program prevents invalid actions (such as borrowing an item that is already out, exceeding a member's borrowing limit, or returning an item that was never borrowed) using a custom exception called LibraryException, so the program never crashes on bad input.

OOP concepts demonstrated


Encapsulation – all fields are private with validated getters/setters
Inheritance – Book, Magazine, and DVD extend the abstract class LibraryItem
Abstraction – LibraryItem is an abstract class defining shared behavior
Polymorphism – the library works with items only through the shared LibraryItem type; the same displayInfo() call behaves differently for each item type
Constructors – used for validation and automatic id generation
Static members – used to track the total number of items created and to generate unique ids
Collections – Map and Set are used to store the catalog, members, and borrowed item ids
Custom Exceptions – LibraryException is used to enforce library rules


Project structure


LibraryItem – abstract base class for all library items
Book, Magazine, DVD – subclasses of LibraryItem
Member – represents a library member and their borrowed items
Library – manages the catalog, members, and borrowing/returning logic
LibraryException – custom exception for library rule violations
Main – console menu that lets the user interact with the system


How to run


Clone the repository
Open the project in your IDE (e.g. IntelliJ IDEA)
Run Main.java
Follow the on-screen menu to add items, add members, borrow/return items, list the catalog, or view the report


Example usage

===== Library Lending System =====
1. Add Item
2. Add Member
3. Borrow Item
4. Return Item
5. List Catalog
6. Report
7. Exit
   Enter choice: 5
   ITEM-1 | Clean Code | Book | loan: 21 days | available
   ITEM-2 | National Geographic | Magazine | loan: 7 days | available
   ITEM-3 | Inception | DVD | loan: 3 days | available