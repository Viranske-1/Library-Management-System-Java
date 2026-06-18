import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println();
            System.out.println("===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Show All Books");
            System.out.println("3. Register Member");
            System.out.println("4. Show All Members");
            System.out.println("5. Borrow Book");
            System.out.println("6. Return Book");
            System.out.println("7. Search Book by Title");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.print("Enter Book ID: ");
                int bookId = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Enter Book Title: ");
                String title = scanner.nextLine();

                System.out.print("Enter Author Name: ");
                String author = scanner.nextLine();

                Book book = new Book(bookId, title, author);
                library.addBook(book);

            } else if (choice == 2) {
                library.showAllBooks();

            } else if (choice == 3) {
                System.out.print("Enter Member ID: ");
                int memberId = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Enter Member Name: ");
                String name = scanner.nextLine();

                Member member = new Member(memberId, name);
                library.addMember(member);

            } else if (choice == 4) {
                library.showAllMembers();

            } else if (choice == 5) {
                System.out.print("Enter Member ID: ");
                int memberId = scanner.nextInt();

                System.out.print("Enter Book ID: ");
                int bookId = scanner.nextInt();

                library.borrowBook(memberId, bookId);

            } else if (choice == 6) {
                System.out.print("Enter Member ID: ");
                int memberId = scanner.nextInt();

                library.returnBook(memberId);

            } else if (choice == 7) {
                System.out.print("Enter book title to search: ");
                String title = scanner.nextLine();

                library.searchBookByTitle(title);

            } else if (choice == 8) {
                System.out.println("Thank you for using the Library Management System.");
                break;

            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }
}
