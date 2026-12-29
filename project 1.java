import java.util.Scanner;

public class Student {
    static int[] id = new int[10];
    static String[] name = new String[10];
    static int[] age = new int[10];
    static String[] course = new String[10];
    static int count = 0;

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("1. add student");
            System.out.println("2. update student");
            System.out.println("3. delete student");
            System.out.println("4. view all students");
            System.out.println("5. exit");
            System.out.print("Enter your choice: ");

            int choice = scan.nextInt();
            scan.nextLine();
            switch (choice) {
                case 1:
                    addStudent(scan);
                    break;
                case 2:
                    updateStudent(scan);
                    break;
                case 3:
                    deleteStudent(scan);
                    break;
                case 4:
                    viewStudent();
                    break;
                case 5:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }
        
    }

    public static void addStudent(Scanner scan) {
        if (count == id.length) {
            System.out.println("Student list is full");
            return;
        }
        System.out.println("Enter the student id");
        id[count] = scan.nextInt();
        scan.nextLine();
        System.out.println("Enter the student name");
        name[count] = scan.nextLine();
        System.out.println("Enter the student age");
        age[count] = scan.nextInt();
        scan.nextLine();
        System.out.println("Enter the student course");
        course[count] = scan.nextLine();
        count++;
        System.out.println("Student added successfully");
    }

    public static void updateStudent(Scanner scan) {
        System.out.println("Enter the student id to update");
        int updateId = scan.nextInt();
        scan.nextLine();
        for (int i = 0; i < count; i++) {
            if (id[i] == updateId) {
                System.out.println("Enter the student name");
                name[i] = scan.nextLine();
                System.out.println("Enter the student age");
                age[i] = scan.nextInt();
                scan.nextLine();
                System.out.println("Enter the student course");
                course[i] = scan.nextLine();
                System.out.println("Student updated successfully");
                return;
            }
        }
        System.out.println("Student not found");
    }

    public static void deleteStudent(Scanner scan) {
        System.out.println("Enter the id you want to delete");
        int deleteId = scan.nextInt();
        for (int i = 0; i < count; i++) {
            if (id[i] == deleteId) {
                for (int j = i; j < count - 1; j++) {
                    id[j] = id[j + 1];
                    name[j] = name[j + 1];
                    age[j] = age[j + 1];
                    course[j] = course[j + 1];
                }
                count--;
                System.out.println("Student deleted successfully");
                return;
            }
        }
        System.out.println("Student not found");
    }

    public static void viewStudent() {
        if (count == 0) {
            System.out.println("No students exist");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println("ID: " + id[i] + ", Name: " + name[i]
                    + ", Age: " + age[i] + ", Course: " + course[i]);
        }
    }
}