package chuong2;
import java.util.ArrayList;
import java.util.Scanner;

public class baitap1ar {
 public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> ds = new ArrayList<>();
        System.out.print("Nhap so luong phan tu n: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap phan tu thu " + (i + 1) + ": ");
            ds.add(sc.nextInt());
        }
        System.out.println("Danh sach vua nhap: " + ds);
        System.out.println("So luong phan tu: " + ds.size());

        sc.close();
    }
}

