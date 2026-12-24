package chuong2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class baitap4arjava {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> ds = new ArrayList<>();

        System.out.print("Nhap so luong phan tu n: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Nhap phan tu thu " + (i + 1) + ": ");
            ds.add(sc.nextInt());
        }

        // 1. Sắp xếp tăng dần
        Collections.sort(ds);
        // 2. Hiển thị kết quả
        System.out.println("Tang dan: " + ds);

        // 3. Sắp xếp giảm dần
        Collections.sort(ds, Collections.reverseOrder());
        // 4. Hiển thị kết quả
        System.out.println("Giam dan: " + ds);

        sc.close();
    }
}
