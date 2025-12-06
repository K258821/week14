class Book {
private String title;
public Book(String title) {
this.title = title;
}
public String getTitle() {
return title;
}
}
class BookFormatter {
public void print(Book b) {
System.out.println("Book Title: " + b.getTitle());
}
}
public class SRPLab {
public static void main(String[] args) {
Book book = new Book("Java Basics");
BookFormatter formatter = new BookFormatter();
formatter.print(book);
}
}
