import java.util.*;

class StudentNotFoundException extends Exception {
    public StudentNotFoundException(String msg) {
        super(msg);
    }
}

class Loader implements Runnable {
    @Override
    public void run() {
        try {
            System.out.print("Loading");
            for (int i = 0; i < 5; i++) {
                Thread.sleep(500);
                System.out.print(".");
            }
            System.out.println();
        } catch (InterruptedException e) {
            System.out.println("Loading interrupted!");
        }
    }
}

class Student {
    private Integer roll;
    private String name;
    private String email;
    private String course;
    private Double marks;

    Student(Integer roll, String name, String email, String course, Double marks) {
        this.roll = roll;
        this.name = name;
        this.email = email;
        this.course = course;
        this.marks = marks;
    }

    public String getGrade() {
        if (marks >= 90) return "A";
        if (marks >= 75) return "B";
        if (marks >= 60) return "C";
        return "D";
    }

    @Override
    public String toString() {
        return "Roll No: " + roll +
                "\nName: " + name +
                "\nEmail: " + email +
                "\nCourse: " + course +
                "\nMarks: " + marks +
                "\nGrade: " + getGrade();
    }
}

public class StudentManagementSystem {

    private Map<Integer, Student> db = new HashMap<>();
    private Scanner sc = new Scanner(System.in);

    public void addStudent() {
        try {
            System.out.print("Enter Roll No: ");
            int roll = Integer.parseInt(sc.nextLine());

            if (db.containsKey(roll))
                throw new Exception("Roll number already exists!");

            System.out.print("Enter Name: ");
            String name = sc.nextLine().trim();
            if (name.isEmpty())
                throw new Exception("Name cannot be empty!");

            System.out.print("Enter Email: ");
            String email = sc.nextLine().trim();
            if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$"))
                throw new Exception("Invalid email!");

            System.out.print("Enter Course: ");
            String course = sc.nextLine().trim();
            if (course.isEmpty())
                throw new Exception("Course cannot be empty!");

            System.out.print("Enter Marks: ");
            double marks = Double.parseDouble(sc.nextLine());
            if (marks < 0 || marks > 100)
                throw new Exception("Marks must be 0–100!");

            Thread t = new Thread(new Loader());
            t.start();
            t.join();

            db.put(roll, new Student(roll, name, email, course, marks));
            System.out.println("Student added successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid number!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Add Student Operation Finished.\n");
        }
    }

    public void displayStudent(int roll) throws StudentNotFoundException {
        if (!db.containsKey(roll))
            throw new StudentNotFoundException("Student Not Found!");
        System.out.println(db.get(roll));
    }

    public static void main(String[] args) {
        StudentManagementSystem s = new StudentManagementSystem();
        Scanner sc = new Scanner(System.in);

        s.addStudent();

        System.out.print("Enter Roll No to display: ");
        int r = Integer.parseInt(sc.nextLine());

        try {
            s.displayStudent(r);
        } catch (StudentNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}
