import java.util.ArrayList;
import java.util.List;

public class Library {
    private static int totalBooks = 0;
    private List<Book> books = new ArrayList<>();

    public static void addBook(Book book) {
        totalBooks++;
    }

    public static int allBooks(){
        return totalBooks;
    }

    public void showBooks(){
        for (Book b : books){
            System.out.println(b);
        }
    }
}
