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
            System.out.println("3. Tìm giá trị lớn nhất");
            System.out.println("4. Hiển thị danh sách (Chức năng 4)");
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
                    if (danhSach.isEmpty()) {
                        System.out.println("=> Danh sách trống!");
                    } else {
                        double max = Collections.max(danhSach);
                        System.out.println("=> Giá trị lớn nhất là: " + max);
                    }
                    break;
                case 4:
                    // --- ĐÂY LÀ CHỨC NĂNG 4 ---
                    if (danhSach.isEmpty()) {
                        System.out.println("=> Danh sách đang trống, không có gì để hiển thị!");
                    } else {
                        System.out.println("=> DANH SÁCH CÁC GIÁ TRỊ:");
                        for (int i = 0; i < danhSach.size(); i++) {
                            System.out.println("Phần tử thứ " + (i + 1) + ": " + danhSach.get(i));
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