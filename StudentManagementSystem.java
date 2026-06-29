import java.util.Scanner;

class Student {
    int id;
    String name;
    int age;
    String course;

    Student(int id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    void display() {
        System.out.println("-----------------------------------");
        System.out.println("Student ID   : " + id);
        System.out.println("Name         : " + name);
        System.out.println("Age          : " + age);
        System.out.println("Course       : " + course);
        System.out.println("-----------------------------------");
    }
}

public class StudentManagementSystem {

    static Scanner sc = new Scanner(System.in);
    static Student[] students = new Student[100];
    static int count = 0;

    public static void addStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        students[count] = new Student(id, name, age, course);
        count++;

        System.out.println("\nStudent Added Successfully!");
    }

    public static void viewStudents() {

        if (count == 0) {
            System.out.println("\nNo Students Found.");
            return;
        }

        for (int i = 0; i < count; i++) {
            students[i].display();
        }
    }

    public static void searchStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (students[i].id == id) {
                students[i].display();
                found = true;
            }
        }

        if (!found)
            System.out.println("Student Not Found.");
    }

    public static void updateStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (students[i].id == id) {

                System.out.print("Enter New Name: ");
                students[i].name = sc.nextLine();

                System.out.print("Enter New Age: ");
                students[i].age = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter New Course: ");
                students[i].course = sc.nextLine();

                System.out.println("Student Updated Successfully.");
                found = true;
            }
        }

        if (!found)
            System.out.println("Student Not Found.");
    }

    public static void deleteStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (students[i].id == id) {

                for (int j = i; j < count - 1; j++) {
                    students[j] = students[j + 1];
                }

                students[count - 1] = null;
                count--;

                System.out.println("Student Deleted Successfully.");
                found = true;
                break;
            }
        }

        if (!found)
            System.out.println("Student Not Found.");
    }

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n====================================");
            System.out.println("   STUDENT MANAGEMENT SYSTEM");
            System.out.println("====================================");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}