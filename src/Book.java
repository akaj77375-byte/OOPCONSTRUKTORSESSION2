public class Book {
    int id;
    String name;
    double price;
    String genre;
    String date;

    Book(int id, String name, double price, String genre, String date) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.genre = genre;
        this.date = date;
    }

    public String vivod() {
        return id + " " + name + " " + price + " " + genre + " " + date;
    }
}
