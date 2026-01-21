import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books = new ArrayList<>();
    private List<Reader> readers = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void removeBook(Book book) {
        books.remove(book);
    }

    public void registerReader(Reader reader) {
        readers.add(reader);
    }

    public void removeReader(Reader reader) {
        readers.remove(reader);
    }

    public void lendBook(String isbn, Reader reader) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn) && book.isAvailable()) {
                book.takeBook();
                System.out.println("Книга выдана: " + book + " → " + reader);
                return;
            }
        }
        System.out.println("Книга недоступна для выдачи");
    }

    public void returnBook(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                book.returnBook();
                System.out.println("Книга возвращена: " + book);
                return;
            }
        }
    }
    @Override
    public String toString() {
        String result = "Библиотека:\nКниги:\n";
        for (Book b : books) {
            result += "  " + b + "\n";
        }
        result += "Читатели:\n";
        for (Reader r : readers) {
            result += "  " + r + "\n";
        }
        return result;
    }
}



