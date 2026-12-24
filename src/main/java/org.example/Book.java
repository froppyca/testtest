public class Book {
    private String title;
    private String author;
    private int year;
    private boolean isAvailable;
    private int rating;

    public void setRating(int rating) {
        if (rating >= 1 && rating <= 5) {
            this.rating = rating;
        }
    }

    public int getRating() {
        return rating;
    }

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.isAvailable = true;
    }

    //тк isavailable приватный
    public boolean isAvailable() {
        return isAvailable;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title != null && !title.isEmpty()) {
            this.title = title;
        }

    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author != null && !author.isEmpty()) {
            this.author = author;
        }

    }

    public boolean borrow() {
        if (isAvailable == true) {
            isAvailable = false;
            return true;
        } else {
            return false;
        }
    }

    public void returnBook() {
        if (isAvailable == false) {
            isAvailable = true;
            System.out.println(" [книга доступна] ");
        }
    }

    public String getInfo() {
        if (isAvailable) {
            return title + " - " + author + "(" + year + " [Доступна])";
        } else {
            return title + " - " + author + "(" + year + "[Выдана])";
        }
    }
}
