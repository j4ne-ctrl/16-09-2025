public class novel {
    private int ISBN;
    private String title;
    private String author;
    private String genre;
    private double price;

    public novel(){
        ISBN = 123456;
        title = "White Nights";
        author = " Fyodor Dostoevsky";
        genre = "Classic";
        price = 9.99;
    }
    public novel(int ISBN, String title, String author, String genre, double price){
        this.ISBN = ISBN;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.price = price;
    }
    public int getISBN() {
        return ISBN;
    }
    public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    }
    public String getGenre() {
        return genre;
    }
    public double getPrice() {
        return price;
    }
    public void setISBN(int ISBN) {
        this.ISBN = ISBN;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public void setGenre(String genre) {
        this.genre = genre;
    }
    public void setPrice(double price) {
        this.price = price;
    }
        
    public void display(){
        System.out.println("ISBN : "+ISBN);
        System.out.println("Title : "+title);
        System.out.println("Author : "+author);
        System.out.println("Genre : "+genre);
        System.out.println("Price : "+price);
    }

}
