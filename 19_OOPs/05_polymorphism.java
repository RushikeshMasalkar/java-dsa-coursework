/*
 * OOP TOPIC 5: POLYMORPHISM
 *
 * Polymorphism means one name can have many forms.
 * Compile-time polymorphism: method overloading (same name, different parameters).
 * Runtime polymorphism: method overriding (child supplies its own implementation).
 */
class polymorphism {
    static class Calculator {
        int multiply(int first, int second) {
            return first * second;
        }

        int multiply(int first, int second, int third) {
            return first * second * third;
        }
    }

    static class Animal {
        void sound() {
            System.out.println("An animal makes a sound.");
        }
    }

    static class Dog extends Animal {
        @Override
        void sound() {
            System.out.println("Dog barks.");
        }
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        System.out.println("Overloading: " + calculator.multiply(2, 3));
        System.out.println("Overloading: " + calculator.multiply(2, 3, 4));

        Animal animalReference = new Dog();
        animalReference.sound(); // Dog's version runs at runtime.
    }
}
