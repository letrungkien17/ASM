import java.util.*;
import java.io.*; // Thêm thư viện để ghi file

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Double> danhSach = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n--- MENU CHƯƠNG TRÌNH ---");
            System.out.println("1. Nhập dữ liệu");
            System.out.println("2. Tính tổng giá trị");
            System.out.println("3. Tìm giá trị lớn nhất");
            System.out.println("4. Hiển thị danh sách");
            System.out.println("5. Lưu vào file JSON (Chức năng 5)");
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
                    double tong = 0;
                    for (double giaTri : danhSach) tong += giaTri;
                    System.out.println("=> Tổng là: " + tong);
                    break;
                case 3:
                    if (!danhSach.isEmpty()) {
                        System.out.println("=> Max: " + Collections.max(danhSach));
                    }
                    break;
                case 4:
                    System.out.println("=> Danh sách: " + danhSach);
                    break;
                case 5:
                    if (danhSach.isEmpty()) {
                        System.out.println("=> Không có dữ liệu để lưu!");
                    } else {
                        try (FileWriter writer = new FileWriter("data.json")) {
                            writer.write("[\n");
                            for (int i = 0; i < danhSach.size(); i++) {
                                writer.write("  " + danhSach.get(i));
                                if (i < danhSach.size() - 1) writer.write(",");
                                writer.write("\n");
                            }
                            writer.write("]");
                            System.out.println("=> Đã lưu thành công vào file data.json!");
                        } catch (IOException e) {
                            System.out.println("=> Lỗi khi ghi file: " + e.getMessage());
                        }
                    }
                    break;
                case 0:
                    System.out.println("Tạm biệt!");
                    break;
            }
        } while (choice != 0);
    }
}