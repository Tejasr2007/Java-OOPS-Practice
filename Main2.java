
class Book {
    int bookId;
    String title;
    boolean available;

    Book(int bookId, String title) {
        this.bookId = bookId;
        this.title = title;
        available = true;
    }
}

class Member {
    int memberId;
    String name;

    Member(int memberId, String name) {
        this.memberId = memberId;
        this.name = name;
    }

    void borrowBook(Library library, Book book) {
        library.issueBook(book, this);
    }

    void returnBook(Library library, Book book) {
        library.returnBook(book);
    }
}

class Library {
    void issueBook(Book book, Member member) {
        if (book.available) {
            book.available = false;
            System.out.println(member.name + " borrowed " + book.title);
        } else {
            System.out.println("Book is already issued");
        }
    }

    void returnBook(Book book) {
        if (!book.available) {
            book.available = true;
            System.out.println(book.title + " returned successfully");
        } else {
            System.out.println("Book is already available");
        }
    }

    void displayBook(Book book) {
        System.out.println("Book ID: " + book.bookId);
        System.out.println("Book Name: " + book.title);
        System.out.println("Available: " + book.available);
    }
}

public class Main2 {
    public static void main(String[] args) {
        Book b1 = new Book(101, "Java Programming");
        Member m1 = new Member(1, "Teju");
        Library library = new Library();

        m1.borrowBook(library, b1);
        m1.borrowBook(library, b1);

        library.displayBook(b1);

        m1.returnBook(library, b1);
        library.displayBook(b1);
    }
}
