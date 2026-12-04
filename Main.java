import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // bns2al 3la 3adad el tollab w lazm ykon positive
        int n = 0;
        while(n <= 0) {
            System.out.print("Enter number of students: ");
            n = input.nextInt();
            if (n <= 0) {
                System.out.println("Number must be positive.");
            }
        }

        Student[] students = new Student[n];

        // bnd5l byanat kol taleb
        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1) + ":");

            int id;
            while(true) {
                System.out.print("Enter ID: ");
                id = input.nextInt();
                if (isIdUsed(students, i, id)) {
                    System.out.println("ID already used. Enter another ID.");
                } else {
                    break;
                }
            }

            System.out.print("Enter name: ");
            String name = input.next();

            double math = readValidGrade(input, "Math");
            double science = readValidGrade(input, "Science");

            students[i] = new Student(id, name, math, science);
        }

        int choice = -1;
        while (choice != 0) {
            printMenu();
            System.out.print("Enter choice: ");
            choice = input.nextInt();

            switch(choice) {
                case 1:
                    displayAll(students);
                    break;
                case 2:
                    searchById(students, input);
                    break;
                case 3:
                    updateGrades(students, input);
                    break;
                case 4:
                    showHighestAverage(students);
                    break;
                case 5:
                    displayPassed(students);
                    break;
                case 6:
                    showPassFailTotals(students);
                    break;
                case 7:
                    displaySorted(students);
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    public static void printMenu() {
        System.out.println("\n1. Display all");
        System.out.println("2. Search by ID");
        System.out.println("3. Update grades");
        System.out.println("4. Highest average");
        System.out.println("5. Display passed students");
        System.out.println("6. Pass/fail totals");
        System.out.println("7. Display sorted by average");
        System.out.println("0. Exit");
    }

    // bn-check lw el id mst5dm abl kda
    public static boolean isIdUsed(Student[] students, int count, int id) {
        for(int i = 0; i < count; i++) {
            if (students[i].getId() == id) {
                return true;
            }
        }
        return false;
    }

    // bna5od daraga sa7 mn 0 l 100
    public static double readValidGrade(Scanner input, String subject) {
        double g = -1;
        while(g < 0 || g > 100) {
            System.out.print("Enter " + subject + " grade (0-100): ");
            g = input.nextDouble();
            if (g < 0 || g > 100) {
                System.out.println("Invalid grade.");
            }
        }
        return g;
    }

    public static Student findById(Student[] students, int id) {
        for (int i = 0; i < students.length; i++) {
            if(students[i].getId() == id) {
                return students[i];
            }
        }
        return null;
    }

    public static void displayAll(Student[] students) {
        System.out.println("Registered students: " + Student.getStudentCount());
        for(int i = 0; i < students.length; i++) {
            students[i].displayInfo();
        }
    }

    public static void searchById(Student[] students, Scanner input) {
        System.out.print("Enter student ID: ");
        int id = input.nextInt();
        Student s = findById(students, id);

        if (s != null) {
            s.displayInfo();
        } else {
            System.out.println("Student not found.");
        }
    }

    // update ll drgat b3d ma nla2y el taleb
    public static void updateGrades(Student[] students, Scanner input) {
        System.out.print("Enter student ID: ");
        int id = input.nextInt();
        Student s = findById(students, id);

        if(s == null) {
            System.out.println("Student not found.");
            return;
        }

        double newMath = readValidGrade(input, "new Math");
        double newScience = readValidGrade(input, "new Science");
        s.setMathGrade(newMath);
        s.setScienceGrade(newScience);
        System.out.println("Grades updated.");
    }

    public static void showHighestAverage(Student[] students) {
        Student top = students[0];
        for (int i = 1; i < students.length; i++) {
            if(students[i].getAverage() > top.getAverage()) {
                top = students[i];
            }
        }
        System.out.println("Student with highest average:");
        top.displayInfo();
    }

    public static void displayPassed(Student[] students) {
        boolean anyPassed = false;
        for (int i = 0; i < students.length; i++) {
            if (students[i].getAverage() >= 60) {
                students[i].displayInfo();
                anyPassed = true;
            }
        }
        if(!anyPassed) {
            System.out.println("No students passed");
        }
    }

    // 3adad el pass w el fail mn getStatus
    public static void showPassFailTotals(Student[] students) {
        int passCount = 0;
        int failCount = 0;
        for(int i = 0; i < students.length; i++) {
            if (students[i].getStatus().equals("Pass")) {
                passCount++;
            } else {
                failCount++;
            }
        }
        System.out.println("Passed: " + passCount);
        System.out.println("Failed: " + failCount);
    }

    // trteeb mn el a3la ll a2al
    public static void displaySorted(Student[] students) {
        Student[] copy = new Student[students.length];
        for (int i = 0; i < students.length; i++) {
            copy[i] = students[i];
        }

        for(int i = 0; i < copy.length - 1; i++) {
            for (int j = 0; j < copy.length - 1 - i; j++) {
                if (copy[j].getAverage() < copy[j + 1].getAverage()) {
                    Student temp = copy[j];
                    copy[j] = copy[j + 1];
                    copy[j + 1] = temp;
                }
            }
        }

        for (int i = 0; i < copy.length; i++) {
            copy[i].displayInfo();
        }
    }
}
