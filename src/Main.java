import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello ASM - Program Started!");
        Scanner sc = new Scanner(System.in);
        List<Double> danhSach = new ArrayList<>();

        System.out.print("Nhập số lượng phần tử muốn thêm: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("Nhập giá trị thứ " + (i + 1) + ": ");
            danhSach.add(sc.nextDouble());
        }
        System.out.println("Đã lưu dữ liệu vào danh sách!");
    }
}