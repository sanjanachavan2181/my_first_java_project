import java.util.*;

public class Library {
    private Map<Integer, Book> books = new HashMap<>();
    private Map<Integer, Member> members = new HashMap<>();

    // ------------------- Book Operations -------------------

    public void addBook(Book book) {
        books.put(book.getId(), book);
    }

    public void updateBook(int id, String newTitle, String newAuthor) {
        Book book = books.get(id);
        if (book != null) {
            book.setTitle(newTitle);
            book.setAuthor(newAuthor);
        } else {
            System.out.println("Book not found.");
        }
    }

    public void deleteBook(int id) {
        books.remove(id);
    }

    public Book searchBook(int id) {
        return books.get(id);
    }

    public void showAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
        } else {
            books.values().forEach(System.out::println);
        }
    }

    // ------------------- Member Operations -------------------

    public void addMember(Member member) {
        members.put(member.getId(), member); // ✅ FIXED
    }

    public void updateMember(int id, String newName) {
        Member member = members.get(id);
        if (member != null) {
            member.setName(newName); // ✅ Use setter instead of re-creating
        } else {
            System.out.println("Member not found.");
        }
    }

    public void deleteMember(int id) {
        members.remove(id);
    }

    public Member searchMember(int id) {
        return members.get(id);
    }

    public void showAllMembers() {
        if (members.isEmpty()) {
            System.out.println("No members in the system.");
        } else {
            members.values().forEach(System.out::println);
        }
    }

    // ------------------- Borrow / Return -------------------

    public void borrowBook(int bookId, int memberId) {
        Book book = books.get(bookId);
        Member member = members.get(memberId);

        if (book == null || member == null) {
            System.out.println("Invalid book or member ID.");
            return;
        }

        if (book.isBorrowed()) {
            System.out.println("Book is already borrowed.");
            return;
        }

        book.setBorrowed(true);
        member.borrowBook(book);
        System.out.println(member.getName() + " borrowed \"" + book.getTitle() + "\".");
    }

    public void returnBook(int bookId, int memberId) {
        Book book = books.get(bookId);
        Member member = members.get(memberId);

        if (book == null || member == null) {
            System.out.println("Invalid book or member ID.");
            return;
        }

        if (!book.isBorrowed()) {
            System.out.println("Book was not borrowed.");
            return;
        }

        book.setBorrowed(false);
        member.returnBook(book);
        System.out.println(member.getName() + " returned \"" + book.getTitle() + "\".");
    }
}