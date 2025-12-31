import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        UserManager userManager = new UserManager();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Library System");
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        User currentUser = userManager.login(username, password);
        if (currentUser == null) {
            System.out.println("Invalid login.");
            return;
        }

        System.out.println("Login successful. Role: " + currentUser.getRole());

        boolean exit = false;
        while (!exit) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Search Book");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");

            if (currentUser.getRole().equals("ADMIN")) {
                System.out.println("4. Add Book");
                System.out.println("5. Update Book");
                System.out.println("6. Delete Book");
                System.out.println("7. Show All Books");
                System.out.println("8. Exit");
            } else {
                System.out.println("4. Exit");
            }

            System.out.print("Choose option: ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Enter book ID to search: ");
                    int id = Integer.parseInt(scanner.nextLine());
                    Book b = library.searchBook(id);
                    System.out.println(b != null ? b : "Not found.");
                    break;
                case 2:
                    System.out.print("Enter book ID to borrow: ");
                    int bid = Integer.parseInt(scanner.nextLine());
                    System.out.print("Enter your member ID: ");
                    int mid = Integer.parseInt(scanner.nextLine());
                    library.borrowBook(bid, mid);
                    break;
                case 3:
                    System.out.print("Enter book ID to return: ");
                    int rid = Integer.parseInt(scanner.nextLine());
                    System.out.print("Enter your member ID: ");
                    int rmid = Integer.parseInt(scanner.nextLine());
                    library.returnBook(rid, rmid);
                    break;
                case 4:
                    if (currentUser.getRole().equals("ADMIN")) {
                        System.out.print("Enter new book ID: ");
                        int newId = Integer.parseInt(scanner.nextLine());
                        System.out.print("Title: ");
                        String title = scanner.nextLine();
                        System.out.print("Author: ");
                        String author = scanner.nextLine();
                        library.addBook(new Book(newId, title, author));
                        System.out.println("Book added.");
                    } else {
                        exit = true;
                    }
                    break;
                case 5:
                    if (currentUser.getRole().equals("ADMIN")) {
                        System.out.print("Enter book ID to update: ");
                        int uid = Integer.parseInt(scanner.nextLine());
                        System.out.print("New title: ");
                        String nt = scanner.nextLine();
                        System.out.print("New author: ");
                        String na = scanner.nextLine();
                        library.updateBook(uid, nt, na);
                    }
                    break;
                case 6:
                    if (currentUser.getRole().equals("ADMIN")) {
                        System.out.print("Enter book ID to delete: ");
                        int did = Integer.parseInt(scanner.nextLine());
                        library.deleteBook(did);
                        System.out.println("Book deleted.");
                    }
                    break;
                case 7:
                    if (currentUser.getRole().equals("ADMIN")) {
                        library.showAllBooks();
                    }
                    break;
                case 8:
                
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
