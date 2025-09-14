public class Book {
    private final String title;
    private final String author;
    private final short year;
    private final boolean status;

    public Book(String title, String author, short year, boolean status){
        this.title = title;
        this.author = author;
        this.year = year;
        this.status = status;

    }
    public String getTitle(String title){
    return title;
    }
    public String getAuthor(String author){
    return author;
    }
    public short getYear(short year) {
    return year;
    }

    public String getStatus(boolean status){
        return Boolean.toString(status);

    }
}
