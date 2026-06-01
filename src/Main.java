//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Book book1 = new Book("The Great Gatsby", "F. Scott Fitzgerald", 10.99);
        Book book2 = new Book("To Kill a Mockingbird", "Harper Lee", 8.99);
        Book book3 = new Book("1984", "George Orwell", 12.99);
        System.out.println(book1);
        System.out.println(book2);
        System.out.println(book3);
    }
}