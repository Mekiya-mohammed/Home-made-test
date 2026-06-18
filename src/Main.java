import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        studentmanager manager = new studentmanager();

        while (true) {

            System.out.println("\n1 Add  2 Show  3 Search  4 Exit");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.print("ID: ");
                String id = sc.nextLine();

                System.out.print("Name: ");
                String name = sc.nextLine();

                System.out.print("Dept: ");
                String dept = sc.nextLine();

                System.out.print("GPA: ");
                double gpa = sc.nextDouble();
                sc.nextLine();

                Student s = new Student(id, name, dept, gpa);
                manager.addStudent(s);
            }

            else if (choice == 2) {
                manager.displayAllStudents();
            }

            else if (choice == 3) {
                System.out.print("Enter ID: ");
                String id = sc.nextLine();
                manager.searchStudent(id);
            }

            else if (choice == 4) {
                break;
            }
        }
    }
}