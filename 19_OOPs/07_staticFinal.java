/*
 * OOP TOPIC 7: static AND final
 *
 * static belongs to the class, so it is shared by all objects.
 * final prevents reassignment, overriding, or inheritance depending on where used.
 */
class staticFinal {
    static class Student {
        static String school = "APN College";
        static int studentCount;
        final int rollNumber;
        String name;

        Student(int rollNumber, String name) {
            this.rollNumber = rollNumber;
            this.name = name;
            studentCount++;
        }

        void display() {
            System.out.println(rollNumber + ": " + name + " - " + school);
        }
    }

    public static void main(String[] args) {
        Student firstStudent = new Student(1, "Asha");
        Student secondStudent = new Student(2, "Ravi");

        firstStudent.display();
        secondStudent.display();
        System.out.println("Students created: " + Student.studentCount);

        Student.school = "Java Academy"; // one shared value changes for both objects
        firstStudent.display();
        secondStudent.display();
        // firstStudent.rollNumber = 3; // Error: rollNumber is final.
    }
}
