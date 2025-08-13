public class Book {
    private String title;
    private String author;
    private String isbn;

    public Book(String bookTitle, String bookAuthor, String bookIsbn) {
        title = bookTitle;
        author = bookAuthor;
        isbn = bookIsbn;
    }

    public String getDetails() {
        String details = "Title: " + title + "\nAuthor: " + author + "\nISBN: " + isbn;
        return details;
    }
}
