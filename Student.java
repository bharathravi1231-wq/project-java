import java.io.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Student {
    private int id;
    private String name;
    private int age;
    private String course;

    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner scan = new Scanner(System.in);
    private static final String FILE_NAME = "Students.txt";

    public Student() {
    }

    public Student(int id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String toFileString() {
        return id + "|" + name + "|" + age + "|" + course;
    }

    @Override
    public String toString() {
        return "ID: " + id + "\n" +
                "Name: " + name + "\n" +
                "Age: " + age + "\n" +
                "Course: " + course + "\n" +
                "------------------";
    }

    public static void main(String[] args) {
        loadFromFile();
        int choice;

        do {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Update Student");
            System.out.println("3. Delete Student");
            System.out.println("4. View Students");
            System.out.println("5. Search Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = readInt();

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
                    searchStudent();
                    break;
                case 6:
                    System.out.println("Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 6);

        scan.close();
    }

    private static void addStudent() {
        System.out.print("Enter ID: ");
        int id = readInt();

        for (Student s : students) {
            if (s.getId() == id) {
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

        students.add(new Student(id, name, age, course));
        saveToFile();
        System.out.println("Student added successfully");
    }

    private static void updateStudent() {
        System.out.print("Enter ID to update: ");
        int id = readInt();

        for (Student s : students) {
            if (s.getId() == id) {
                System.out.print("Enter New Name: ");
                s.setName(scan.nextLine());

                System.out.print("Enter New Age: ");
                int age = readInt();
                if (age <= 0) {
                    System.out.println("Invalid age");
                    return;
                }
                s.setAge(age);

                System.out.print("Enter New Course: ");
                s.setCourse(scan.nextLine());

                saveToFile();
                System.out.println("Student updated successfully");
                return;
            }
        }
        System.out.println("Student not found");
    }

    private static void deleteStudent() {
        System.out.print("Enter ID to delete: ");
        int id = readInt();

        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            Student s = iterator.next();
            if (s.getId() == id) {
                iterator.remove();
                saveToFile();
                System.out.println("Student deleted successfully");
                return;
            }
        }
        System.out.println("Student not found");
    }

    private static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
    }

    // புதிதாக சேர்க்கப்பட்ட Search வசதி
    private static void searchStudent() {
        if (students.isEmpty()) {
            System.out.println("No students found");
            return;
        }

        System.out.print("Search by (1) ID or (2) Name: ");
        int option = readInt();
        boolean found = false;

        if (option == 1) {
            System.out.print("Enter Student ID: ");
            int searchId = readInt();
            for (Student s : students) {
                if (s.getId() == searchId) {
                    System.out.println("\n--- Search Result ---");
                    System.out.println(s);
                    found = true;
                    break;
                }
            }
        } else if (option == 2) {
            System.out.print("Enter Student Name: ");
            String searchName = scan.nextLine().toLowerCase();
            System.out.println("\n--- Search Results ---");
            for (Student s : students) {
                if (s.getName().toLowerCase().contains(searchName)) {
                    System.out.println(s);
                    found = true;
                }
            }
        } else {
            System.out.println("Invalid search option");
            return;
        }

        if (!found) {
            System.out.println("Student not found");
        }
    }

    private static void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                writer.write(s.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    private static void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|", -1);
                if (parts.length == 4) {
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    int age = Integer.parseInt(parts[2]);
                    String course = parts[3];
                    students.add(new Student(id, name, age, course));
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }

    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scan.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }
}
