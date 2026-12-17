package chuong2;
import java.util.Scanner;
public class baitap82java {
public String tenSp;
    public double donGia;
    public double giamGia;

    // Hàm tạo 3 tham số: có giảm giá
    public baitap82java(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

    // Hàm tạo 2 tham số: không giảm giá
    public baitap82java(String tenSp, double donGia) {
        this(tenSp, donGia, 0);
    }

    private double getThueNhapKhau() {
        return donGia * 0.1;
    }

    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ten san pham: ");
        tenSp = sc.nextLine();
        System.out.print("Nhap don gia: ");
        donGia = sc.nextDouble();
        System.out.print("Nhap giam gia: ");
        giamGia = sc.nextDouble();
    }

    public void xuat() {
        System.out.println("Ten san pham: " + tenSp);
        System.out.println("Don gia: " + donGia);
        System.out.println("Giam gia: " + giamGia);
        System.out.println("Thue nhap khau: " + getThueNhapKhau());
    }

    public static void main(String[] args) {
        baitap82java sp1 = new baitap82java("Laptop", 15000000, 500000);
        baitap82java sp2 = new baitap82java("Chuot", 200000);

        sp1.xuat();
        System.out.println("----------");
        sp2.xuat();
    }
}

