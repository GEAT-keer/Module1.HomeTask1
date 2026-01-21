public class Main {
    public static void main(String[] args) {
        Book book1 = new Book("1984", "Джордж Оруэлл", "ISBN001", 2);
        Book book2 = new Book("Мастер и Маргарита", "Булгаков", "ISBN002", 1);
        Book book3 = new Book("Java для начинающих", "Шилдт", "ISBN003", 3);

        Reader reader1 = new Reader("Иван", 1);
        Reader reader2 = new Reader("Анна", 2);

        Library library = new Library();

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        library.registerReader(reader1);
        library.registerReader(reader2);

        System.out.println(library);

        library.lendBook("ISBN001", reader1);
        library.lendBook("ISBN002", reader2);

        library.returnBook("ISBN001");
        library.removeBook(book3);

        System.out.println(library);

    }
}
