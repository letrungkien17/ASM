import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Double> danhSach = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n--- MENU CHƯƠNG TRÌNH ---");
            System.out.println("1. Nhập dữ liệu");
            System.out.println("2. Tính tổng giá trị");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Nhập số lượng phần tử: ");
                    int n = sc.nextInt();
                    for (int i = 0; i < n; i++) {
                        System.out.print("Nhập giá trị thứ " + (i + 1) + ": ");
                        danhSach.add(sc.nextDouble());
                    }
                    break;
                case 2:
                    // Chức năng 2: Tính tổng
                    double tong = 0;
                    for (double giaTri : danhSach) {
                        tong += giaTri;
                    }
                    System.out.println("Tổng các giá trị trong danh sách là: " + tong);
                    break;
                case 0:
                    System.out.println("Thoát chương trình!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
    }
}