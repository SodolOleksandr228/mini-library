public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Book book1 = new Book("Dota Guide", "Sasha",(short) 2020, true);
        Book book2 = new Book("Java Guide", "Nikita",(short) 2025, true);
        Book book3 = new Book("harry potter", "J. K. Rowling",(short) 1997, false);
        Library.addBook(book1);
        Library.addBook(book2);
        Library.addBook(book3);

        Library.allBooks();



    }
}