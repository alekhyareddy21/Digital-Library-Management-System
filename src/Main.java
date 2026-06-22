import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while (true) {

            System.out.println("\n===== DIGITAL LIBRARY =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Update Book");
            System.out.println("6. Issue Book");
            System.out.println("7. Return Book");
            System.out.println("8. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();

                    Book book = new Book(id, title, author, quantity);

                    library.addBook(book);

                    break;

                case 2:

                    library.viewBooks();

                    break;

                case 3:

                    sc.nextLine();

                    System.out.print("Enter Book Title: ");
                    String searchTitle = sc.nextLine();

                    library.searchBook(searchTitle);

                    break;

                case 4:

                    System.out.print("Enter Book ID to Delete: ");
                    int deleteId = sc.nextInt();

                    library.deleteBook(deleteId);

                    break;

                case 5:

                    System.out.print("Enter Book ID to Update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Title: ");
                    String newTitle = sc.nextLine();

                    System.out.print("Enter New Author: ");
                    String newAuthor = sc.nextLine();

                    System.out.print("Enter New Quantity: ");
                    int newQuantity = sc.nextInt();

                    library.updateBook(updateId, newTitle, newAuthor, newQuantity);

                    break;

                case 6:

                    System.out.print("Enter Book ID to Issue: ");
                    int issueId = sc.nextInt();

                    library.issueBook(issueId);

                    break;

                case 7:

                    System.out.print("Enter Book ID to Return: ");
                    int returnId = sc.nextInt();

                    library.returnBook(returnId);

                    break;

                case 8:

                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);

                    break;

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}