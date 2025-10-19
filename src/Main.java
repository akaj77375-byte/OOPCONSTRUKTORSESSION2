//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Library l1 = new Library(1, "Central", "Bishkek", createBooks("A"));
        Library l2 = new Library(2, "City", "Osh", createBooks("B"));
        Library l3 = new Library(3, "School", "Naryn", createBooks("C"));


        Library[] libs = {l1, l2, l3};

        Book[] foundBooks = new Book[0];
        for (int i = 0; i < libs.length; i++) {
            if (libs[i].id == 2) {
                foundBooks = libs[i].books;
                break;
            }
        }


        System.out.println("bioblyteka 2:");
        for (int i = 0; i < foundBooks.length; i++) {
            System.out.println(foundBooks[i]);
        }
    }


    static Book[] createBooks(String mark) {
        Book[] books = new Book[5];
        for (int i = 0; i < books.length; i++) {
            books[i] = new Book(
                    i + 1,
                    "Book" + mark + (i + 1),
                    10 + i * 2,
                    i == 0 ? "Drama" :
                            i == 1 ? "Comedy" :
                                    i == 2 ? "Fantasy" :
                                            i == 3 ? "Detective" : "Sci-Fi",
                    "2025-01-0" + (i + 1)
            );
        }
        return books;

        }
}