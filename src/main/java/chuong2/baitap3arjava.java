package chuong2;
import java.util.ArrayList;
import java.util.Scanner; 
public class baitap3arjava {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> ds = new ArrayList<>();
        System.out.print("Nhap so luong sinh vien n: ");
        int n = sc.nextInt();
        sc.nextLine(); 
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap ho ten sinh vien thu " + (i + 1) + ": ");
            ds.add(sc.nextLine());
        }  
        System.out.println("Danh sach sinh vien:");
        for (int i = 0; i < ds.size(); i++) {
            System.out.println((i + 1) + ". " + ds.get(i));
        }
        System.out.println("Tong so sinh vien: " + ds.size());

        sc.close();
    }
}
