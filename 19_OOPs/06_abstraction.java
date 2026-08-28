/*
 * OOP TOPIC 6: ABSTRACTION
 *
 * Abstraction shows what an object does and hides how it does it.
 * An abstract class can contain both complete and abstract methods.
 * An interface defines a contract that implementing classes must follow.
 */
class abstraction {
    abstract static class Shape {
        abstract double area();

        void describe() {
            System.out.println("A shape has an area.");
        }
    }

    static class Circle extends Shape {
        private double radius;

        Circle(double radius) {
            this.radius = radius;
        }

        @Override
        double area() {
            return Math.PI * radius * radius;
        }
    }

    interface Payment {
        void pay(double amount);
    }

    static class UpiPayment implements Payment {
        @Override
        public void pay(double amount) {
            System.out.println("Paid Rs. " + amount + " using UPI.");
        }
    }

    public static void main(String[] args) {
        Shape shape = new Circle(3);
        shape.describe();
        System.out.printf("Circle area: %.2f%n", shape.area());

        Payment payment = new UpiPayment();
        payment.pay(250);
    }
}
