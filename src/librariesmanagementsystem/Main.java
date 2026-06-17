/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package librariesmanagementsystem;

/**
 *
 * @author EL-Tx
 */
public class Main {

    public static void main(String[] args) {

        Library library = new Library();

        Book book1 = new Book("ISBN001", "Java Programming", "James");
        Book book2 = new Book("ISBN002", "Database Systems", "Mary");
        Book book3 = new Book("ISBN003", "Networks", "John");

        Member member1 = new Member("M001", "Elvis");
        Member member2 = new Member("M002", "Brian");

        // Use the actual method names from your Library class
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        library.addMember(member1);
        library.addMember(member2);

        System.out.println("=== LENDING BOOK ===");
        library.lendBook("M001", "ISBN001");

        System.out.println();

        System.out.println("=== TRYING TO LEND SAME BOOK AGAIN ===");
        library.lendBook("M002", "ISBN001");

        System.out.println();

        System.out.println("=== RETURNING BOOK ===");
        library.returnBook("M001", "ISBN001");

        System.out.println();

        System.out.println("=== BORROWING AGAIN AFTER RETURN ===");
        library.lendBook("M002", "ISBN001");
    }
}
