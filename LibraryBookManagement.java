
// Library Book Management Mini Project
// Using OOP concepts

import java.util.*;

// ------------------ Book Class -------------------
class Book {
    private int id;
    private String title;
    private String author;
    private boolean isIssued;

    // Constructor
    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    // Getters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isIssued() { return isIssued; }

    // Issue the book
    public void issueBook() {
        if (!isIssued) {
            isIssued = true;
            System.out.println(title + " has been issued.");
        } else {
            System.out.println(title + " is already issued.");
        }
    }

    // Return the book
    public void returnBook() {
        if (isIssued) {
            isIssued = false;
            System.out.println(title + " has been returned.");
        } else {
            System.out.println(title + " was not issued.");
        }
    }

    @Override
    public String toString() {
        return "Book ID: " + id + ", Title: " + title + ", Author: " + author +
               ", Status: " + (isIssued ? "Issued" : "Available");
    }
}

// ------------------ Member Class -------------------
class Member {
    private int memberId;
    private String name;

    // Constructor
    public Member(int memberId, String name) {
        this.memberId = memberId;
        this.name = name;
    }

    public int getMemberId() { return memberId; }
    public String getName() { return name; }

    @Override
    public String toString() {
        return "Member ID: " + memberId + ", Name: " + name;
    }
}

// ------------------ Library Class -------------------
class Library {
    private List<Book> books;
    private List<Member> members;

    // Constructor
    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    // Add book
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.getTitle());
    }

    // Add member
    public void addMember(Member member) {
        members.add(member);
        System.out.println("Member added: " + member.getName());
    }

    // Display all books
    public void showAllBooks() {
        System.out.println("\n----- All Books in Library -----");
        for (Book b : books) {
            System.out.println(b);
        }
    }

    // Issue a book
    public void issueBook(int bookId) {
        for (Book b : books) {
            if (b.getId() == bookId) {
                b.issueBook();
                return;
            }
        }
        System.out.println("Book not found!");
    }

    // Return a book
    public void returnBook(int bookId) {
        for (Book b : books) {
            if (b.getId() == bookId) {
                b.returnBook();
                return;
            }
        }
        System.out.println("Book not found!");
    }
}

// ------------------ Main Class -------------------
public class LibraryBookManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        // Sample data
        library.addBook(new Book(1, "Gunahon Ka Devta", "Dharmveer Bharti"));
        library.addBook(new Book(2, "Gaban", "Munshi Premchand"));
        library.addBook(new Book(3, "Malgudi Days", "R.K. Narayan"));

        library.addMember(new Member(101, "Ram"));
        library.addMember(new Member(102, "Ravi"));

        int choice;
        do {
            System.out.println("\n===== Library Management Menu =====");
            System.out.println("1. Show All Books");
            System.out.println("2. Add Book");
            System.out.println("3. Add Member");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch(choice) {
                case 1:
                    library.showAllBooks();
                    break;
                case 2:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    library.addBook(new Book(id, title, author));
                    break;
                case 3:
                    System.out.print("Enter Member ID: ");
                    int mid = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Member Name: ");
                    String name = sc.nextLine();
                    library.addMember(new Member(mid, name));
                    break;
                case 4:
                    System.out.print("Enter Book ID to issue: ");
                    int issueId = sc.nextInt();
                    library.issueBook(issueId);
                    break;
                case 5:
                    System.out.print("Enter Book ID to return: ");
                    int returnId = sc.nextInt();
                    library.returnBook(returnId);
                    break;
                case 6:
                    System.out.println("Exiting Library Management System...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
