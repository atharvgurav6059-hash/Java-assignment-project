
package com.library;

import java.util.ArrayList;
import java.util.Scanner;

public class Library implements FinePolicy {

    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Member> members = new ArrayList<>();

    // Find Book
    public Book findBook(int id) {

        for (Book b : books) {
            if (b.getBookId() == id) {
                return b;
            }
        }

        return null;
    }

    // Find Member
    public Member findMember(int id) {

        for (Member m : members) {
            if (m.getMemberId() == id) {
                return m;
            }
        }

        return null;
    }

    // Add Book
    public void addBook(Book book) {

        if (findBook(book.getBookId()) != null) {
            throw new IllegalArgumentException("Book ID already exists!");
        }

        books.add(book);
        System.out.println("Book added successfully!");
    }

    // Remove Book
    public void removeBook(int id) {

        Book book = findBook(id);

        if (book == null) {
            throw new IllegalArgumentException("Book not found!");
        }

        if (book.isIssued()) {
            throw new IllegalStateException("Book is already issued!");
        }

        books.remove(book);
        System.out.println("Book removed successfully!");
    }

    // Register Member
    public void registerMember(Member member) {

        if (findMember(member.getMemberId()) != null) {
            throw new IllegalArgumentException("Member ID already exists!");
        }

        members.add(member);
        System.out.println("Member registered successfully!");
    }

    // Issue Book
    public void issueBook(int bookId, int memberId) {

        Book book = findBook(bookId);
        Member member = findMember(memberId);

        if (book == null || member == null) {
            throw new IllegalArgumentException("Book or Member not found!");
        }

        if (book.isIssued()) {
            throw new IllegalStateException("Book already issued!");
        }

        member.borrowBook(book);
        book.setIssued(true);

        System.out.println("Book issued successfully!");
    }

    // Return Book
    public void returnBook(int bookId, int memberId, int lateDays) {

        Book book = findBook(bookId);
        Member member = findMember(memberId);

        if (book == null || member == null) {
            throw new IllegalArgumentException("Book or Member not found!");
        }

        if (!book.isIssued()) {
            throw new IllegalStateException("Book is not issued!");
        }

        if (lateDays < 0) {
            throw new IllegalArgumentException("Invalid late days!");
        }

        member.returnBook(book);
        book.setIssued(false);

        double fine = calculateFine(lateDays);

        System.out.println("Book returned successfully!");
        System.out.println("Fine Amount: Rs. " + fine);
    }

    // Display Books
    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available!");
            return;
        }

        for (Book b : books) {
            b.displayBook();
            System.out.println("------------------");
        }
    }

    // Display Members
    public void displayMembers() {

        if (members.isEmpty()) {
            System.out.println("No members registered!");
            return;
        }

        for (Member m : members) {
            m.displayDetails();
            System.out.println("------------------");
        }
    }

    // Main Method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        int choice = 0;

        do {

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Register Member");
            System.out.println("4. Display Books");
            System.out.println("5. Display Members");
            System.out.println("6. Issue Book");
            System.out.println("7. Return Book");
            System.out.println("8. Exit");

            try {

                System.out.print("Enter Choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:

                        System.out.print("Enter Book ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Book Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Author: ");
                        String author = sc.nextLine();

                        library.addBook(new Book(id, name, author));
                        break;

                    case 2:

                        System.out.print("Enter Book ID: ");
                        library.removeBook(Integer.parseInt(sc.nextLine()));
                        break;

                    case 3:

                        System.out.print("Enter Member ID: ");
                        int mid = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Member Name: ");
                        String mname = sc.nextLine();

                        library.registerMember(new Member(mid, mname));
                        break;

                    case 4:

                        library.displayBooks();
                        break;

                    case 5:

                        library.displayMembers();
                        break;

                    case 6:

                        System.out.print("Enter Book ID: ");
                        int bid = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Member ID: ");
                        int memberId = Integer.parseInt(sc.nextLine());

                        library.issueBook(bid, memberId);
                        break;

                    case 7:

                        System.out.print("Enter Book ID: ");
                        int rb = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Member ID: ");
                        int rm = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Late Days: ");
                        int days = Integer.parseInt(sc.nextLine());

                        library.returnBook(rb, rm, days);
                        break;

                    case 8:

                        System.out.println("Thank you!");
                        break;

                    default:

                        System.out.println("Invalid Choice!");
                }

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number!");
                choice = 0;

            } catch (IllegalArgumentException | IllegalStateException e) {

                System.out.println("Error: " + e.getMessage());
            }

        } while (choice != 8);

        sc.close();
    }
}
