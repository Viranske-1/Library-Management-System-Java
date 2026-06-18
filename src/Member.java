public class Member extends Person {
    private int borrowedBookId;

    public Member(int id, String name) {
        super(id, name);
        this.borrowedBookId = -1;
    }

    public int getId() {
        return id;
    }

    public int getBorrowedBookId() {
        return borrowedBookId;
    }

    public boolean hasBorrowedBook() {
        return borrowedBookId != -1;
    }

    public void borrowBook(int bookId) {
        borrowedBookId = bookId;
    }

    public void returnBook() {
        borrowedBookId = -1;
    }

    @Override
    public void displayInfo() {
        System.out.println("Member ID: " + id);
        System.out.println("Member Name: " + name);

        if (borrowedBookId == -1) {
            System.out.println("Borrowed Book: None");
        } else {
            System.out.println("Borrowed Book ID: " + borrowedBookId);
        }

        System.out.println("-------------------------");
    }
}
