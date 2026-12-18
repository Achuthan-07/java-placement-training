public class E03_BookDetails {
    static class Book {
        private String title;
        private String author;
        private double price;

        public Book() {
            this.title = "Unknown";
            this.author = "Anonymous";
            this.price = 0.0;
        }

        public Book(String title, String author, double price) {
            this.title = title;
            this.author = author;
            this.price = Math.max(0.0, price);
        }

        @Override
        public String toString() {
            return "Book[title=" + title + ", author=" + author + ", price=" + price + "]";
        }
    }

    public static void main(String[] args) {
        Book b1 = new Book();
        Book b2 = new Book("Effective Java", "Joshua Bloch", 650.0);
        System.out.println(b1);
        System.out.println(b2);
    }
}
