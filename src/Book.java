public class Book {
    private String title;
    private String author;
    private String isbn;
    private int copies;

    public Book(String title, String author, String isbn, int copies) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.copies = copies;
    }

    public String getIsbn() {
        return isbn;
    }

    public boolean isAvailable() {
        return copies > 0;
    }

    public void takeBook() {
        copies--;
    }

    public void returnBook() {
        copies++;
    }

    @Override
    public String toString() {
        return title + " — " + author + " (ISBN: " + isbn + ", экземпляров: " + copies + ")";
    }
}



