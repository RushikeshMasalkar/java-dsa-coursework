/*
 * OOP TOPIC 1: CLASSES AND OBJECTS
 *
 * A class is a blueprint. An object is a real item created from that blueprint.
 * Fields store data and methods describe behavior.
 */
class classesObjects {
    static class Student {
        String name;
        int age;

        void study() {
            System.out.println(name + " is studying.");
        }

        void introduce() {
            System.out.println("Name: " + name + ", Age: " + age);
        }
    }

    public static void main(String[] args) {
        Student firstStudent = new Student();
        firstStudent.name = "Asha";
        firstStudent.age = 20;

        Student secondStudent = new Student();
        secondStudent.name = "Ravi";
        secondStudent.age = 21;

        firstStudent.introduce();
        firstStudent.study();
        secondStudent.introduce();
    }
}
