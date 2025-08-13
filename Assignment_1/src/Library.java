import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books;

    public Library() {
        books = new ArrayList<Book>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void removeBook(String isbn) {
        for (Book b : books) {
            // Does the string of details contain isbn?
            if (b.getDetails().contains(isbn))
                books.remove(b);
        }
    }

    public void printBooks() {
        for (Book b : books) {
            System.out.println(b.getDetails() + "\n");
        }
    }
}
