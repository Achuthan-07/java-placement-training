public class I15_LibraryItemHierarchy {
    static class LibraryItem {
        protected final String id;
        protected final String title;
        private boolean checkedOut = false;

        LibraryItem(String id, String title) {
            this.id = id;
            this.title = title;
        }

        void checkout() {
            if (!checkedOut) {
                checkedOut = true;
                System.out.println("Checked out: " + title);
            }
        }

        double calculateLateFee(int daysLate) {
            return Math.max(0, daysLate) * 2.0;
        }
    }

    static class Book extends LibraryItem {
        Book(String id, String title) {
            super(id, title);
        }

        @Override
        double calculateLateFee(int daysLate) {
            return Math.max(0, daysLate) * 5.0;
        }
    }

    static class Magazine extends LibraryItem {
        Magazine(String id, String title) {
            super(id, title);
        }

        @Override
        double calculateLateFee(int daysLate) {
            return Math.max(0, daysLate) * 3.0;
        }
    }

    public static void main(String[] args) {
        LibraryItem[] items = {
            new Book("B1", "Clean Code"),
            new Magazine("M1", "Tech Monthly")
        };
        for (LibraryItem item : items) {
            item.checkout();
            System.out.println(item.title + " 4-day late fee: Rs." + item.calculateLateFee(4));
        }
    }
}
