
package com.library;

import java.util.ArrayList;

public class Member extends Person {

    private ArrayList<Book> borrowedBooks;

    public Member(int id, String name) {

        super(id, name);

        borrowedBooks = new ArrayList<>();
    }

    public int getMemberId() {
        return getId();
    }

    public String getMemberName() {
        return getName();
    }

    public void borrowBook(Book book) {

        if (borrowedBooks.size() >= 3) {
            throw new IllegalStateException(
                "Maximum 3 books allowed!"
            );
        }

        borrowedBooks.add(book);
    }

    public void returnBook(Book book) {

        if (!borrowedBooks.contains(book)) {
            throw new IllegalStateException(
                "Book not borrowed by this member!"
            );
        }

        borrowedBooks.remove(book);
    }

    @Override
    public void displayDetails() {

        System.out.println("Member ID: " + getId());
        System.out.println("Member Name: " + getName());
        System.out.println("Borrowed Books: " + borrowedBooks.size());
    }
}
