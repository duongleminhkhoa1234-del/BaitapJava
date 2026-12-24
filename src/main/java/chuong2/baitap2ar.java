package chuong2;
import java.util.ArrayList;
import java.util.Scanner;
public class baitap2ar {
 public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> ds = new ArrayList<>();

        System.out.print("Nhap so luong phan tu n: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Nhap phan tu thu " + (i + 1) + ": ");
            ds.add(sc.nextDouble());
        }
        System.out.println("Danh sach: " + ds);
        double tong = 0;
        for (double x : ds) {
            tong += x;
        }
        System.out.println("Tong: " + tong);
        if (ds.size() > 0) {
            System.out.println("Trung binh cong: " + tong / ds.size());
        } else {
            System.out.println("Danh sach rong, khong tinh duoc trung binh.");
        }

        sc.close();
    }
}
