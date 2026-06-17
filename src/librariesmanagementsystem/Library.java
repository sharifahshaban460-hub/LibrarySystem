/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package librariesmanagementsystem;

/**
 *
 * @author EL-Tx
 */
import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books;
    private ArrayList<Member> members;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void addMember(Member member) {
        members.add(member);
    }

    public Book findBook(String isbn) {

        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }

        return null;
    }

    public Member findMember(String memberId) {

        for (Member member : members) {
            if (member.getMemberId().equals(memberId)) {
                return member;
            }
        }

        return null;
    }

    public void lendBook(String memberId, String isbn) {

        Book book = findBook(isbn);
        Member member = findMember(memberId);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        if (member == null) {
            System.out.println("Member not found.");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Book is already on loan. Lending rejected.");
            return;
        }

        book.setAvailable(false);

        System.out.println(
                member.getName() +
                " borrowed \"" +
                book.getTitle() + "\"");
    }

    public void returnBook(String memberId, String isbn) {

        Book book = findBook(isbn);
        Member member = findMember(memberId);

        if (book == null || member == null) {
            System.out.println("Invalid return operation.");
            return;
        }

        book.setAvailable(true);

        System.out.println(
                member.getName() +
                " returned \"" +
                book.getTitle() + "\"");
    }

    public Book searchBookByTitle(String title) {

        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }

        return null;
    }

    @Override
    public String toString() {

        String result = "\n===== LIBRARY BOOKS =====\n";

        for (Book book : books) {
            result += book + "\n";
        }

        result += "\n===== MEMBERS =====\n";

        for (Member member : members) {
            result += member + "\n";
        }

        return result;
    }
}
