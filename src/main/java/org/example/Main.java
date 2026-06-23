package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Library library = new Library();
        boolean running = true;

        while (running) {
            System.out.println("===== Library Lending System =====");
            System.out.println("1. Add Item");
            System.out.println("2. Add Member");
            System.out.println("3. Borrow Item");
            System.out.println("4. Return Item");
            System.out.println("5. List Catalog");
            System.out.println("6. Report");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {
                case 1:
                    addItem(scanner, library);
                    break;
                case 2:
                    addMember(scanner, library);
                    break;
                case 3:
                    borrowItem(scanner, library);
                    break;
                case 4:
                    returnItem(scanner, library);
                    break;
                case 5:
                    library.listCatalog();
                    break;
                case 6:
                    library.printReport();
                    break;
                case 7:
                    running = false;
                    System.out.println("Goodbye.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }

    private static void addItem(Scanner scanner, Library library) {
        System.out.println("Choose item type: 1. org.example.Book  2. org.example.Magazine  3. org.example.DVD");
        System.out.print("Enter choice: ");
        int type;
        try {
            type = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
            return;
        }

        try {
            if (type == 1) {
                System.out.print("Title: ");
                String title = scanner.nextLine();
                System.out.print("Author: ");
                String author = scanner.nextLine();
                System.out.print("Pages: ");
                int pages = Integer.parseInt(scanner.nextLine());
                Book book = new Book(title, author, pages);
                library.addItem(book);
                System.out.println("Item added successfully. Its id is: " + book.getId());
            } else if (type == 2) {
                System.out.print("Title: ");
                String title = scanner.nextLine();
                System.out.print("Issue number: ");
                int issueNumber = Integer.parseInt(scanner.nextLine());
                Magazine magazine = new Magazine(title, issueNumber);
                library.addItem(magazine);
                System.out.println("Item added successfully. Its id is: " + magazine.getId());
            } else if (type == 3) {
                System.out.print("Title: ");
                String title = scanner.nextLine();
                System.out.print("Runtime (minutes): ");
                int runtime = Integer.parseInt(scanner.nextLine());
                DVD dvd = new DVD(title, runtime);
                library.addItem(dvd);
                System.out.println("Item added successfully. Its id is: " + dvd.getId());
            } else {
                System.out.println("Invalid item type.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid number entered.");
        } catch (IllegalArgumentException e) {
            System.out.println("Could not add item: " + e.getMessage());
        }
    }

    private static void addMember(Scanner scanner, Library library) {
        System.out.print("Member id: ");
        String memberId = scanner.nextLine();
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Max allowed items: ");

        try {
            int maxAllowed = Integer.parseInt(scanner.nextLine());
            Member member = new Member(memberId, name, maxAllowed);
            library.addMember(member);
            System.out.println("Added member " + memberId);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number entered.");
        } catch (IllegalArgumentException e) {
            System.out.println("Could not add member: " + e.getMessage());
        }
    }

    private static void borrowItem(Scanner scanner, Library library) {
        System.out.print("Member id: ");
        String memberId = scanner.nextLine();
        System.out.print("Item id: ");
        String itemId = scanner.nextLine();

        try {
            library.borrowItem(memberId, itemId);
            System.out.println("Borrowed " + itemId + " to " + memberId + ".");
        } catch (LibraryException e) {
            System.out.println("Could not borrow: " + e.getMessage());
        }
    }

    private static void returnItem(Scanner scanner, Library library) {
        System.out.print("Member id: ");
        String memberId = scanner.nextLine();
        System.out.print("Item id: ");
        String itemId = scanner.nextLine();

        try {
            library.returnItem(memberId, itemId);
            System.out.println("Returned " + itemId + " from " + memberId + ".");
        } catch (LibraryException e) {
            System.out.println("Could not return: " + e.getMessage());
        }
    }
}
