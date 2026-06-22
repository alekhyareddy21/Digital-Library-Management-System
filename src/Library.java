import java.util.ArrayList;

public class Library {

    ArrayList<Book> books = new ArrayList<>();

    // Add Book
    public void addBook(Book book) {

        books.add(book);

        FileManager.saveData(
            book.id + "," +
            book.title + "," +
            book.author + "," +
            book.quantity
        );

        System.out.println("Book Added Successfully!");
    }

    // View Books
    public void viewBooks() {

        if (books.isEmpty()) {
            System.out.println("No Books Available!");
            return;
        }

        System.out.println("\n===== BOOK LIST =====");

        for (Book b : books) {
            System.out.println(
                "ID: " + b.id +
                " | Title: " + b.title +
                " | Author: " + b.author +
                " | Quantity: " + b.quantity
            );
        }
    }

    // Search Book
    public void searchBook(String title) {

        for (Book b : books) {

            if (b.title.equalsIgnoreCase(title)) {

                System.out.println("\nBook Found!");
                System.out.println(
                    "ID: " + b.id +
                    " | Title: " + b.title +
                    " | Author: " + b.author +
                    " | Quantity: " + b.quantity
                );

                return;
            }
        }

        System.out.println("Book Not Found!");
    }

    // Delete Book
    public void deleteBook(int id) {

        for (Book b : books) {

            if (b.id == id) {
                books.remove(b);
                System.out.println("Book Deleted Successfully!");
                return;
            }
        }

        System.out.println("Book Not Found!");
    }

    // Update Book
    public void updateBook(int id, String newTitle,
                           String newAuthor, int newQuantity) {

        for (Book b : books) {

            if (b.id == id) {

                b.title = newTitle;
                b.author = newAuthor;
                b.quantity = newQuantity;

                System.out.println("Book Updated Successfully!");
                return;
            }
        }

        System.out.println("Book Not Found!");
    }

    // Issue Book
    public void issueBook(int id) {

        for (Book b : books) {

            if (b.id == id) {

                if (b.quantity > 0) {

                    b.quantity--;

                    System.out.println("Book Issued Successfully!");
                    return;

                } else {

                    System.out.println("Book Out Of Stock!");
                    return;
                }
            }
        }

        System.out.println("Book Not Found!");
    }

    // Return Book
    public void returnBook(int id) {

        for (Book b : books) {

            if (b.id == id) {

                b.quantity++;

                System.out.println("Book Returned Successfully!");
                return;
            }
        }

        System.out.println("Book Not Found!");
    }

    // Count Total Books
    public void countBooks() {

        System.out.println(
            "Total Books In Library: " + books.size()
        );
    }

    // Show Available Books
    public void showAvailableBooks() {

        System.out.println("\n===== AVAILABLE BOOKS =====");

        boolean found = false;

        for (Book b : books) {

            if (b.quantity > 0) {

                found = true;

                System.out.println(
                    "ID: " + b.id +
                    " | Title: " + b.title +
                    " | Author: " + b.author +
                    " | Quantity: " + b.quantity
                );
            }
        }

        if (!found) {
            System.out.println("No Books Available!");
        }
    }
}