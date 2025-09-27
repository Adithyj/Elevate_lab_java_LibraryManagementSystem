import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

 class LibraryManagementSystem {

    // ---------- Book Class ----------
    static class Book {
        private int id;
        private String title;
        private String author;
        private boolean isIssued;

        public Book(int id, String title, String author) {
            this.id = id;
            this.title = title;
            this.author = author;
            this.isIssued = false;
        }

        public int getId() { return id; }
        public String getTitle() { return title; }
        public String getAuthor() { return author; }
        public boolean isIssued() { return isIssued; }

        public void issueBook() { isIssued = true; }
        public void returnBook() { isIssued = false; }

        @Override
        public String toString() {
            return "[" + id + "] " + title + " by " + author +
                   (isIssued ? " (Issued)" : " (Available)");
        }
    }

    // ---------- User Class ----------
    static class User {
        private int id;
        private String name;
        private List<Book> issuedBooks;

        public User(int id, String name) {
            this.id = id;
            this.name = name;
            this.issuedBooks = new ArrayList<>();
        }

        public int getId() { return id; }
        public String getName() { return name; }
        public List<Book> getIssuedBooks() { return issuedBooks; }

        public void issueBook(Book book) {
            issuedBooks.add(book);
        }

        public void returnBook(Book book) {
            issuedBooks.remove(book);
        }

        @Override
        public String toString() {
            return "User[" + id + "] " + name + " | Books issued: " + issuedBooks.size();
        }
    }

    // ---------- Library Class ----------
    static class Library {
        private List<Book> books;
        private List<User> users;

        public Library() {
            books = new ArrayList<>();
            users = new ArrayList<>();
        }

        public void addBook(Book book) { books.add(book); }
        public void addUser(User user) { users.add(user); }

        public void showAvailableBooks() {
            System.out.println("\nAvailable Books:");
            for (Book book : books) {
                if (!book.isIssued()) System.out.println(book);
            }
        }

        public void issueBookToUser(int bookId, int userId) {
            Book book = findBookById(bookId);
            User user = findUserById(userId);

            if (book == null || user == null) {
                System.out.println("Invalid Book/User ID");
                return;
            }

            if (!book.isIssued()) {
                book.issueBook();
                user.issueBook(book);
                System.out.println("Book issued successfully to " + user.getName());
            } else {
                System.out.println("Book already issued!");
            }
        }

        public void returnBookFromUser(int bookId, int userId) {
            Book book = findBookById(bookId);
            User user = findUserById(userId);

            if (book == null || user == null) {
                System.out.println("Invalid Book/User ID");
                return;
            }

            if (book.isIssued()) {
                book.returnBook();
                user.returnBook(book);
                System.out.println("Book returned successfully by " + user.getName());
            } else {
                System.out.println("This book was not issued.");
            }
        }

        private Book findBookById(int id) {
            for (Book b : books) if (b.getId() == id) return b;
            return null;
        }

        private User findUserById(int id) {
            for (User u : users) if (u.getId() == id) return u;
            return null;
        }
    }

    // ---------- Main Method ----------
    public static void main(String[] args) {
        Library library = new Library();

        // Sample data
        library.addBook(new Book(1, "Clean Code", "Robert C. Martin"));
        library.addBook(new Book(2, "Effective Java", "Joshua Bloch"));
        library.addUser(new User(1, "Alice"));
        library.addUser(new User(2, "Bob"));

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Show Available Books");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> library.showAvailableBooks();
                case 2 -> {
                    System.out.print("Enter Book ID: ");
                    int bId = sc.nextInt();
                    System.out.print("Enter User ID: ");
                    int uId = sc.nextInt();
                    library.issueBookToUser(bId, uId);
                }
                case 3 -> {
                    System.out.print("Enter Book ID: ");
                    int bId = sc.nextInt();
                    System.out.print("Enter User ID: ");
                    int uId = sc.nextInt();
                    library.returnBookFromUser(bId, uId);
                }
                case 4 -> {
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
