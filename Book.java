
package com.library;

public class Book {

    private int bookId;
    private String bookName;
    private String author;
    private boolean issued;

    public Book(int bookId, String bookName, String author) {

        if (bookId <= 0 || bookName == null || bookName.trim().isEmpty()
                || author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid book details!");
        }

        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.issued = false;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isIssued() {
        return issued;
    }

    public void setIssued(boolean issued) {
        this.issued = issued;
    }

    public void displayBook() {

        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Status: " + (issued ? "Issued" : "Available"));
    }
}
