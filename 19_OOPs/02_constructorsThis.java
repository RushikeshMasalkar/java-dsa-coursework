/*
 * OOP TOPIC 2: CONSTRUCTORS AND this
 *
 * A constructor runs automatically when an object is created.
 * It has the same name as its class and has no return type.
 * this refers to the current object. It separates fields from parameters
 * when they have the same name.
 */
class constructorsThis {
    static class Book {
        String title;
        double price;

        Book() {
            this("Unknown", 0.0);
        }

        Book(String title, double price) {
            this.title = title;
            this.price = price;
        }

        void display() {
            System.out.println(title + " - Rs. " + price);
        }
    }

    public static void main(String[] args) {
        Book defaultBook = new Book();
        Book javaBook = new Book("Learn Java", 499.0);

        defaultBook.display();
        javaBook.display();
    }
}
