
import java.util.*;
import java.io.*;

// ==================================
// 1. OOPS - ABSTRACTION
// ==================================

abstract class Person {

    protected String name;
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    abstract void displayDetails();
}

// ==================================
// 2. OOPS - INHERITANCE + ENCAPSULATION
// ==================================

class Student extends Person {

    private int id;
    private String department;
    private double marks;

    public Student(int id, String name, int age,
            String department, double marks) {

        super(name, age);

        this.id = id;
        this.department = department;
        this.marks = marks;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getMarks() {
        return marks;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    // OOPS - POLYMORPHISM (OVERRIDING)

    @Override
    void displayDetails() {

        System.out.println("Student ID : " + id);
        System.out.println("Name       : " + name);
        System.out.println("Age        : " + age);
        System.out.println("Department : " + department);
        System.out.println("Marks      : " + marks);
        System.out.println("-----------------------------");
    }

    public String toFile() {
        return id + "," + name + "," + age + ","
                + department + "," + marks;
    }
}

// ==================================
// 3. MAIN CLASS
// ==================================

public class StudentManagementSystem {

    // COLLECTION - ARRAYLIST

    static ArrayList<Student> students = new ArrayList<>();

    static final String FILE_NAME = "students.txt";

    static Scanner sc = new Scanner(System.in);

    // ==================================
    // JAVA CORE - ADD STUDENT
    // ==================================

    static void addStudent() {

        try {

            System.out.print("Enter ID: ");
            int id = Integer.parseInt(sc.nextLine());

            if (id <= 0) {
                System.out.println("ID must be positive!");
                return;
            }

            // COLLECTION - DUPLICATE CHECK

            for (Student s : students) {

                if (s.getId() == id) {
                    System.out.println("ID already exists!");
                    return;
                }
            }

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            System.out.print("Enter Marks: ");
            double marks = Double.parseDouble(sc.nextLine());

            if (name.trim().isEmpty() ||
                    department.trim().isEmpty() ||
                    age <= 0 || marks < 0 || marks > 100) {

                System.out.println("Invalid student details!");
                return;
            }

            Student student = new Student(
                    id, name, age, department, marks);

            students.add(student);

            saveToFile();

            System.out.println("Student Added Successfully!");

        } catch (NumberFormatException e) {

            System.out.println("Please Enter Valid Input!");
        }
    }

    // ==================================
    // VIEW STUDENTS
    // ==================================

    static void viewStudents() {

        if (students.isEmpty()) {

            System.out.println("No Student Records Found!");
            return;
        }

        for (Student s : students) {

            s.displayDetails();
        }
    }

    // ==================================
    // SEARCH STUDENT
    // ==================================

    static void searchStudent() {

        try {

            System.out.print("Enter Student ID: ");

            int id = Integer.parseInt(sc.nextLine());

            for (Student s : students) {

                if (s.getId() == id) {

                    s.displayDetails();
                    return;
                }
            }

            System.out.println("Student Not Found!");

        } catch (NumberFormatException e) {

            System.out.println("Invalid ID!");
        }
    }

    // ==================================
    // DELETE STUDENT
    // ==================================

    static void deleteStudent() {

        try {

            System.out.print("Enter Student ID: ");

            int id = Integer.parseInt(sc.nextLine());

            boolean removed = students.removeIf(
                    s -> s.getId() == id);

            if (removed) {

                saveToFile();

                System.out.println("Student Deleted Successfully!");

            } else {

                System.out.println("Student Not Found!");
            }

        } catch (NumberFormatException e) {

            System.out.println("Invalid ID!");
        }
    }

    // ==================================
    // UPDATE STUDENT
    // ==================================

    static void updateStudent() {

        try {

            System.out.print("Enter Student ID: ");

            int id = Integer.parseInt(sc.nextLine());

            for (Student s : students) {

                if (s.getId() == id) {

                    System.out.print("Enter New Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter New Age: ");
                    int age = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter New Department: ");
                    String department = sc.nextLine();

                    System.out.print("Enter New Marks: ");
                    double marks = Double.parseDouble(sc.nextLine());

                    if (name.trim().isEmpty() ||
                            department.trim().isEmpty() ||
                            age <= 0 || marks < 0 || marks > 100) {

                        System.out.println("Invalid Details!");
                        return;
                    }

                    s.setName(name);
                    s.setAge(age);
                    s.setDepartment(department);
                    s.setMarks(marks);

                    saveToFile();

                    System.out.println("Student Updated Successfully!");

                    return;
                }
            }

            System.out.println("Student Not Found!");

        } catch (NumberFormatException e) {

            System.out.println("Invalid Input!");
        }
    }

    // ==================================
    // COLLECTION - SORT STUDENTS
    // ==================================

    static void sortStudents() {

        students.sort(
                Comparator.comparingDouble(Student::getMarks)
                        .reversed());

        System.out.println("Students Sorted By Marks:");

        viewStudents();
    }

    // ==================================
    // FILE HANDLING - WRITE
    // ==================================

    static void saveToFile() {

        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter(FILE_NAME))) {

            for (Student s : students) {

                bw.write(s.toFile());

                bw.newLine();
            }

            System.out.println("File Saved Successfully!");

        } catch (IOException e) {

            System.out.println("File Error: " + e.getMessage());
        }
    }

    // ==================================
    // FILE HANDLING - READ
    // ==================================

    static void loadFromFile() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader br = new BufferedReader(
                new FileReader(file))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length != 5) {
                    continue;
                }

                try {

                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    int age = Integer.parseInt(data[2]);
                    String department = data[3];
                    double marks = Double.parseDouble(data[4]);

                    if (id <= 0 || age <= 0 ||
                            name.trim().isEmpty() ||
                            department.trim().isEmpty() ||
                            marks < 0 || marks > 100) {
                        continue;
                    }

                    boolean duplicate = false;

                    for (Student s : students) {
                        if (s.getId() == id) {
                            duplicate = true;
                            break;
                        }
                    }

                    if (!duplicate) {
                        students.add(
                                new Student(
                                        id, name, age,
                                        department, marks));
                    }

                } catch (NumberFormatException e) {

                    System.out.println("Skipping invalid record!");
                }
            }

        } catch (IOException e) {

            System.out.println("Unable to Read File!");
        }
    }

    // ==================================
    // MAIN METHOD - MENU DRIVEN PROGRAM
    // ==================================

    public static void main(String[] args) {

        loadFromFile();

        while (true) {

            System.out.println("\n================================");
            System.out.println("   STUDENT MANAGEMENT SYSTEM");
            System.out.println("================================");

            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Sort By Marks");
            System.out.println("7. Save Student Data");
            System.out.println("8. Exit");

            System.out.print("Enter Your Choice: ");

            String input = sc.nextLine();

            try {

                int choice = Integer.parseInt(input);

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
                        sortStudents();
                        break;

                    case 7:
                        saveToFile();
                        break;

                    case 8:
                        saveToFile();
                        System.out.println("Thank You!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } catch (NumberFormatException e) {

                System.out.println("Enter a Valid Menu Number!");
            }
        }
    }
}
