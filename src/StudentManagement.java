import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagement {

    private static final ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT =====");
            System.out.println("1. Them sinh vien");
            System.out.println("2. Hien thi danh sach");
            System.out.println("3. Thoat");

            int choice = inputInt(sc, "Lua chon cua ban: ");

            switch (choice) {
                case 1:
                    addStudent(sc);
                    break;
                case 2:
                    displayStudents();
                    break;
                case 3:
                    System.out.println("Tam biet!");
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }

    private static void addStudent(Scanner sc) {
        System.out.println("\n--- THEM SINH VIEN ---");
        System.out.print("Nhap ten: ");
        String name = sc.nextLine();

        int age = inputInt(sc, "Nhap tuoi: ");
        double gpa = inputDouble(sc, "Nhap GPA: ");

        Student student = new Student(name, age, gpa);
        students.add(student);

        System.out.println("Them sinh vien thanh cong!");
    }

    private static void displayStudents() {
        System.out.println("\n--- DANH SACH SINH VIEN ---");
        if (students.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }

        for (int i = 0; i < students.size(); i++) {
            System.out.println((i + 1) + ". " + students.get(i));
        }
    }


    private static int inputInt(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Nhap sai! Vui long nhap so nguyen.");
            }
        }
    }


    private static double inputDouble(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            try {
                return Double.parseDouble(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Nhap sai! Vui long nhap so thuc.");
            }
        }
    }
}
