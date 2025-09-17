public class noveltest {
    public static void main(String[] args) {
        novel book1 = new novel(12345, "The Great Gatsby", "F. Scott Fitzgerald", "historical", 10.99);
        novel book2 = new novel(67890, "To Kill a Mockingbird", "Harper Lee", "classic", 12.99);

        book1.display();
        System.out.println();
        book2.display();
    }
}
