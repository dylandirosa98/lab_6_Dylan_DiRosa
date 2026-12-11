/*

Name: Dylan DiRosa

Email: ddirosa898@students.camdencc.edu

References:

Collaborated with:

*/

import java.io.File;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        File file = new File("student_info.txt");
        if (!file.exists()) {
            System.out.println("File doesn't exist");
            return;
        }

        Scanner fileInput = new Scanner(file);
        int count = Integer.parseInt(fileInput.nextLine().trim());
        Student[] students = new Student[count];

        for (int i = 0; i < count; i++) {
            String name = fileInput.nextLine().trim();
            String[] years = fileInput.nextLine().trim().split("-");
            String[] grades = fileInput.nextLine().trim().split(",");

            double total = 0;
            for (String grade : grades) {
                total += Double.parseDouble(grade.trim());
            }

            students[i] = new Student(name, total / grades.length,
                    Integer.parseInt(years[0].trim()), Integer.parseInt(years[1].trim()));
        }
        fileInput.close();

        Scanner input = new Scanner(System.in);
        int choice = 0;
        while (choice != 6) {
            System.out.println("1. Print all students");
            System.out.println("2. Search for students with name");
            System.out.println("3. Search for students with GPA");
            System.out.println("4. Search for students with an enrollment year");
            System.out.println("5. Search for students with a graduation year");
            System.out.println("6. Save all student names to a file and Exit");
            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(input.nextLine().trim());

            if (choice == 1) {
                printAll(students);
            } else if (choice == 2) {
                searchName(students, input);
            } else if (choice == 3) {
                searchGpa(students, input);
            } else if (choice == 4) {
                searchEnrollmentYear(students, input);
            } else if (choice == 5) {
                searchGraduationYear(students, input);
            } else if (choice == 6) {
                saveNames(students);
            } else {
                System.out.println("Invalid choice");
            }
        }
    }

    public static void printAll(Student[] students) {
        for (Student student : students) {
            student.printInfo();
        }
    }

    public static void searchName(Student[] students, Scanner input) {
        System.out.print("Enter a name: ");
        String name = input.nextLine().trim();
        boolean found = false;
        for (Student student : students) {
            if (student.getName().equalsIgnoreCase(name)) {
                student.printInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No student found");
        }
    }

    public static void searchGpa(Student[] students, Scanner input) {
        System.out.println("1. Greater than or equal to");
        System.out.println("2. Less than or equal to");
        System.out.println("3. Equal to");
        System.out.print("Enter your choice: ");
        int option = Integer.parseInt(input.nextLine().trim());
        if (option < 1 || option > 3) {
            System.out.println("Invalid choice");
            return;
        }

        System.out.print("Enter a GPA: ");
        double gpa = Double.parseDouble(input.nextLine().trim());
        for (Student student : students) {
            if (option == 1 && student.getGpa() >= gpa) {
                student.printInfo();
            } else if (option == 2 && student.getGpa() <= gpa) {
                student.printInfo();
            } else if (option == 3 && student.getGpa() == gpa) {
                student.printInfo();
            }
        }
    }

    public static void searchEnrollmentYear(Student[] students, Scanner input) {
        System.out.print("Enter an enrollment year: ");
        int year = Integer.parseInt(input.nextLine().trim());
        for (Student student : students) {
            if (student.getEnrollmentYear() == year) {
                student.printInfo();
            }
        }
    }

    public static void searchGraduationYear(Student[] students, Scanner input) {
        System.out.print("Enter a graduation year: ");
        int year = Integer.parseInt(input.nextLine().trim());
        for (Student student : students) {
            if (student.getGraduationYear() == year) {
                student.printInfo();
            }
        }
    }

    public static void saveNames(Student[] students) throws Exception {
        PrintWriter output = new PrintWriter("student_names.txt");
        for (Student student : students) {
            output.println(student.getName());
        }
        output.close();
        System.out.println("Names saved to student_names.txt");
    }
}
