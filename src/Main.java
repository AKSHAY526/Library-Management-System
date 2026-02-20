
import entities.Book;
import entities.Patron;
import entities.Transaction;
import entities.Reservation;
import Enum.PatronStatus;
import services.BookService;
import services.PatronService;
import services.TransactionService;
import services.ReservationService;
import services.LibraryManager;
import observer.NotificationService;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Initialize services
        BookService bookService = new BookService();
        PatronService patronService = new PatronService();
        TransactionService transactionService = new TransactionService();
        ReservationService reservationService = new ReservationService();

        LibraryManager libraryManager = new LibraryManager(bookService, patronService, transactionService, reservationService);
        libraryManager.addObserver(new NotificationService());

        // Preload test data
        libraryManager.registerPatron(new Patron("P001", "Akshay", "akshay@example.com", LocalDate.now(), PatronStatus.ACTIVE));
        libraryManager.registerPatron(new Patron("P002", "Ravi", "ravi@example.com", LocalDate.now(), PatronStatus.ACTIVE));
        libraryManager.addBook(new Book("Clean Code", "Robert C. Martin", "ISBN123", 2008));
        libraryManager.addBook(new Book("Effective Java", "Joshua Bloch", "ISBN456", 2018));

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Library Management System ===");
            System.out.println("1. Book Operations");
            System.out.println("2. Patron Operations");
            System.out.println("3. Transaction Operations");
            System.out.println("4. Reservation Operations");
            System.out.println("5. Exit");
            System.out.print("Select option: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> bookMenu(scanner, libraryManager);
                case 2 -> patronMenu(scanner, libraryManager);
                case 3 -> transactionMenu(scanner, libraryManager);
                case 4 -> reservationMenu(scanner, libraryManager);
                case 5 -> System.out.println("Exiting system...");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 5);

        scanner.close();
    }

    // --- Book Menu ---
    private static void bookMenu(Scanner scanner, LibraryManager libraryManager) {
        int choice;
        do {
            System.out.println("\n--- Book Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. List All Books");
            System.out.println("3. Search by ISBN");
            System.out.println("4. Update Book");
            System.out.println("5. Delete Book");
            System.out.println("6. Back");
            System.out.print("Select option: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter author: ");
                    String author = scanner.nextLine();
                    System.out.print("Enter ISBN: ");
                    String isbn = scanner.nextLine();
                    System.out.print("Enter publication year: ");
                    int year = scanner.nextInt();
                    scanner.nextLine();
                    libraryManager.addBook(new Book(title, author, isbn, year));
                    System.out.println("Book added.");
                }
                case 2 -> libraryManager.getAllBooks().forEach(System.out::println);
                case 3 -> {
                    System.out.print("Enter ISBN: ");
                    String isbn = scanner.nextLine();
                    Book book = libraryManager.searchByIsbn(isbn);
                    System.out.println(book != null ? book : "Book not found.");
                }
                case 4 -> {
                    System.out.print("Enter ISBN to update: ");
                    String isbn = scanner.nextLine();
                    Book book = libraryManager.searchByIsbn(isbn);
                    if (book != null) {
                        System.out.print("Enter new title: ");
                        book.setTitle(scanner.nextLine());
                        System.out.print("Enter new author: ");
                        book.setAuthor(scanner.nextLine());
                        System.out.print("Enter new publication year: ");
                        book.setPublicationYear(scanner.nextInt());
                        scanner.nextLine();
                        System.out.println("Book updated.");
                    } else {
                        System.out.println("Book not found.");
                    }
                }
                case 5 -> {
                    System.out.print("Enter ISBN to delete: ");
                    String isbn = scanner.nextLine();
                    libraryManager.deleteBook(isbn);
                    System.out.println("Book deleted.");
                }
            }
        } while (choice != 6);
    }

    // --- Patron Menu ---
    private static void patronMenu(Scanner scanner, LibraryManager libraryManager) {
        int choice;
        do {
            System.out.println("\n--- Patron Menu ---");
            System.out.println("1. Register Patron");
            System.out.println("2. Update Patron");
            System.out.println("3. Delete Patron");
            System.out.println("4. View Patron History");
            System.out.println("5. Back");
            System.out.print("Select option: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Patron ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Contact Info: ");
                    String contact = scanner.nextLine();
                    Patron patron = new Patron(id, name, contact, LocalDate.now(), PatronStatus.ACTIVE);
                    libraryManager.registerPatron(patron);
                    System.out.println("Patron registered.");
                }
                case 2 -> {
                    System.out.print("Enter Patron ID to update: ");
                    String id = scanner.nextLine();
                    Patron existing = libraryManager.getPatronById(id);
                    if (existing != null) {
                        System.out.print("Enter new Name: ");
                        existing.setName(scanner.nextLine());
                        System.out.print("Enter new Contact Info: ");
                        existing.setContactInfo(scanner.nextLine());
                        System.out.println("Patron updated.");
                    } else {
                        System.out.println("Patron not found.");
                    }
                }
                case 3 -> {
                    System.out.print("Enter Patron ID to delete: ");
                    String id = scanner.nextLine();
                    libraryManager.deletePatron(id);
                    System.out.println("Patron deleted.");
                }
                case 4 -> {
                    System.out.print("Enter Patron ID: ");
                    String id = scanner.nextLine();
                    libraryManager.getPatronHistory(id).forEach(System.out::println);
                }
            }
        } while (choice != 5);
    }

    // --- Transaction Menu ---
        private static void transactionMenu(Scanner scanner, LibraryManager libraryManager) {
            int choice;
            do {
                System.out.println("\n--- Transaction Menu ---");
                System.out.println("1. Checkout Book");
                System.out.println("2. Return Book");
                System.out.println("3. Back");
                System.out.print("Select option: ");
                choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter Patron ID: ");
                        String patronId = scanner.nextLine();
                        System.out.print("Enter ISBN: ");
                        String isbn = scanner.nextLine();
                        try {
                            Transaction tx = libraryManager.checkoutBook(patronId, isbn);
                            System.out.println("Checkout successful: " + tx);
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                    }
                    case 2 -> {
                        System.out.print("Enter Patron ID: ");
                        String patronId = scanner.nextLine();
                        System.out.print("Enter ISBN: ");
                        String isbn = scanner.nextLine();
                        try {
                            Transaction tx = libraryManager.returnBook(patronId, isbn);
                            System.out.println("Return processed: " + tx);
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                    }
                }
            } while (choice != 3);
        }

        // --- Reservation Menu ---
        private static void reservationMenu(Scanner scanner, LibraryManager libraryManager) {
            int choice;
            do {
                System.out.println("\n--- Reservation Menu ---");
                System.out.println("1. Reserve Book");
                System.out.println("2. View Reservations by Book");
                System.out.println("3. View Reservations by Patron");
                System.out.println("4. Cancel Reservation");
                System.out.println("5. Back");
                System.out.print("Select option: ");
                choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter Patron ID: ");
                        String patronId = scanner.nextLine();
                        System.out.print("Enter ISBN: ");
                        String isbn = scanner.nextLine();
                        try {
                            Reservation res = libraryManager.reserveBook(patronId, isbn);
                            System.out.println("Reservation successful: " + res);
                        } catch (Exception e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                    }
                    case 2 -> {
                        System.out.print("Enter ISBN: ");
                        String isbn = scanner.nextLine();
                        libraryManager.getReservationsByBook(isbn).forEach(System.out::println);
                    }
                    case 3 -> {
                        System.out.print("Enter Patron ID: ");
                        String patronId = scanner.nextLine();
                        libraryManager.getReservationsByPatron(patronId).forEach(System.out::println);
                    }
                    case 4 -> {
                        System.out.print("Enter Reservation ID to cancel: ");
                        String resId = scanner.nextLine();
                        libraryManager.cancelReservation(resId);
                        System.out.println("Reservation cancelled.");
                    }
                }
            } while (choice != 5);
        }
    }