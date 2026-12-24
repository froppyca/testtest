public class Library {
    private String name; //название библиотеки
    private Book[] books; //массив книг
    private int bookCount; //сколького сейчас книг

    public Library(String name, int maxSize) {
        this.name = name;
        this.books = new Book[maxSize];
        this.bookCount = 0;
    }

    public void addBook(Book book) {
        if (bookCount < books.length) {
            books[bookCount] = book;
            bookCount++;
        } else {
            System.out.println("библиотека заполнена");
        }
    }

    public void findByAuthor(String author) {
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getAuthor().equals(author)) {
                System.out.println(books[i].getInfo());
            }
        }
    }

    //only available
    public void printAvailable() {
        for (int i = 0; i < bookCount; i++) {
            if (books[i].isAvailable()) {
                System.out.println(books[i].getInfo());
            }
        }
    }

    public void getStatus() {
        int available = 0;
        int borrowed = 0;
        for (int i = 0; i < bookCount; i++) {
            if (books[i].isAvailable()) {
                available++;
            } else {
                borrowed++;
            }
        }

        System.out.println("Библиотека " + name);
        System.out.println("Всего книг: " + bookCount);
        System.out.println("Доступно: " + available);
        System.out.println("Выдано: " + borrowed);

    }

    //возвр книги с макс рейтингом
    public Book getBestBook() {
        Book bestBook = books[0];
        for (int i = 0; i < bookCount; i++) {
            if (books[i].getRating() > bestBook.getRating()) {
                bestBook = books[i];
            }
        }
        return bestBook;
    }
}
