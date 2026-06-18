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
        System.out.println("Book added successfully.");
    }

    public void addMember(Member member) {
        members.add(member);
        System.out.println("Member registered successfully.");
    }

    public void showAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available in the library.");
            return;
        }

        for (Book book : books) {
            book.displayBook();
        }
    }

    public void showAllMembers() {
        if (members.isEmpty()) {
            System.out.println("No members registered.");
            return;
        }

        for (Member member : members) {
            member.displayInfo();
        }
    }

    public Book findBookById(int bookId) {
        for (Book book : books) {
            if (book.getId() == bookId) {
                return book;
            }
        }

        return null;
    }

    public Member findMemberById(int memberId) {
        for (Member member : members) {
            if (member.getId() == memberId) {
                return member;
            }
        }

        return null;
    }

    public void borrowBook(int memberId, int bookId) {
        Member member = findMemberById(memberId);
        Book book = findBookById(bookId);

        if (member == null) {
            System.out.println("Member not found.");
            return;
        }

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("This book is already borrowed.");
            return;
        }

        if (member.hasBorrowedBook()) {
            System.out.println("This member has already borrowed a book.");
            return;
        }

        book.borrowBook();
        member.borrowBook(bookId);

        System.out.println("Book borrowed successfully.");
    }

    public void returnBook(int memberId) {
        Member member = findMemberById(memberId);

        if (member == null) {
            System.out.println("Member not found.");
            return;
        }

        if (!member.hasBorrowedBook()) {
            System.out.println("This member has not borrowed any book.");
            return;
        }

        int bookId = member.getBorrowedBookId();
        Book book = findBookById(bookId);

        if (book != null) {
            book.returnBook();
        }

        member.returnBook();

        System.out.println("Book returned successfully.");
    }

    public void searchBookByTitle(String title) {
        boolean found = false;

        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                book.displayBook();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No book found with that title.");
        }
    }
}
