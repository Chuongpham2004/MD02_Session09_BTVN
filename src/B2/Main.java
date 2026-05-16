package B2;

public class Main {
    public static Book[] books = new Book[3];
    public static void main(String[] args) {
        books[0] = new Book("The Great Gatsby", "F. Scott Fitzgerald", 10.99);
        books[1] = new Book("To Kill a Mockingbird", "Harper Lee", 8.99);
        books[2] = new Book("1984", "George Orwell", 9.99);

        System.out.println("----- LIST OF BOOKS -----");
        for (Book book : books) {
            book.printInfo();
            System.out.println();
        }
    }
}
