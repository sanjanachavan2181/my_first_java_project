import java.util.ArrayList;
import java.util.List;

public class Member {
    private int id;
    private String name;
    private List<Book> borrowedBooks = new ArrayList<>();

    public Member(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void borrowBook(Book book) {
        borrowedBooks.add(book);
    }

    public void returnBook(Book book) {
        borrowedBooks.remove(book);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(id + ": " + name + " - Borrowed Books: ");
        if (borrowedBooks.isEmpty()) {
            sb.append("None");
        } else {
            for (Book book : borrowedBooks) {
                sb.append("\"").append(book.getTitle()).append("\" ");
            }
        }
        return sb.toString();
    }
}
