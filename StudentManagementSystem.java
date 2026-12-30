
import java.util.*;
import java.io.*;

// Student class - OOP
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
}

// Main class
public class StudentManagementSystem {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner scan = new Scanner(System.in);

    static final String FILE_NAME = "Students.txt";

    public static void main(String[] args) {

        loadFromFile();

        boolean running = true;

        // WHILE LOOP
        while (running) {

            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Update Student");
            System.out.println("3. Delete Student");
            System.out.println("4. View Students");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            int choice = readInt();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    updateStudent();
                    break;

                case 3:
                    deleteStudent();
                    break;

                case 4:
                    viewStudents();
                    break;

                case 5:
                    saveToFile();
                    running = false;
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }

        scan.close();
    }

    // ADD STUDENT
    static void addStudent() {

        System.out.print("Enter ID: ");
        int id = readInt();

        // FOR LOOP
        for (Student s : students) {
            if (s.id == id) {
                System.out.println("ID already exists");
                return;
            }
        }

        System.out.print("Enter Name: ");
        String name = scan.nextLine();

        System.out.print("Enter Age: ");
        int age = readInt();

        if (age <= 0) {
            System.out.println("Invalid age");
            return;
        }

        System.out.print("Enter Course: ");
        String course = scan.nextLine();

        Student student = new Student(id, name, age, course);

        // COLLECTION
        students.add(student);

        saveToFile();

        System.out.println("Student added successfully");
    }

    // UPDATE STUDENT
    static void updateStudent() {

        System.out.print("Enter ID to update: ");
        int id = readInt();

        for (Student s : students) {

            if (s.id == id) {

                System.out.print("Enter New Name: ");
                s.name = scan.nextLine();

                System.out.print("Enter New Age: ");
                int age = readInt();

                if (age <= 0) {
                    System.out.println("Invalid age");
                    return;
                }

                s.age = age;

                System.out.print("Enter New Course: ");
                s.course = scan.nextLine();

                saveToFile();

                System.out.println("Student updated successfully");
                return;
            }
        }

        System.out.println("Student not found");
    }

    // DELETE STUDENT
    static void deleteStudent() {

        System.out.print("Enter ID to delete: ");
        int id = readInt();

        Iterator<Student> iterator = students.iterator();

        while (iterator.hasNext()) {

            Student s = iterator.next();

            if (s.id == id) {

                iterator.remove();

                saveToFile();

                System.out.println("Student deleted successfully");
                return;
            }
        }

        System.out.println("Student not found");
    }

    // VIEW STUDENTS
    static void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found");
            return;
        }

        for (Student s : students) {

            System.out.println("ID: " + s.id);
            System.out.println("Name: " + s.name);
            System.out.println("Age: " + s.age);
            System.out.println("Course: " + s.course);

            System.out.println("------------------");
        }
    }

    // FILE WRITING
    static void saveToFile() {

        try (BufferedWriter writer =
             new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Student s : students) {

                writer.write(
                    s.id + "|" + s.name + "|" +
                    s.age + "|" + s.course
                );

                writer.newLine();
            }

        } catch (IOException e) {

            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    // FILE READING
    static void loadFromFile() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader =
            new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length == 4) {

                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    int age = Integer.parseInt(data[2]);
                    String course = data[3];

                    students.add(
                        new Student(id, name, age, course)
                    );
                }
            }

        } catch (IOException | NumberFormatException e) {

            System.out.println("Error loading file: " + e.getMessage());
        }
    }

    // INTEGER INPUT VALIDATION
    static int readInt() {

        while (true) {

            try {
                return Integer.parseInt(scan.nextLine());

            } catch (NumberFormatException e) {

                System.out.print("Enter a valid number: ");
            }
        }
    }
}
