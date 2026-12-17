package chuong2;

import java.util.Scanner;

public class baitap62java {
public String tenSp;
    public double donGia;
    public double giamGia;

    public double getThueNhapKhau() {
        return donGia * 0.1;
    }

    public void nhap() {
        Scanner Scanner= new Scanner(System.in);
        System.out.print("Nhap ten san pham: ");
        tenSp = Scanner.nextLine();
        System.out.print("Nhap don gia: ");
        donGia = Scanner.nextDouble();
        System.out.print("Nhap giam gia: ");
        giamGia = Scanner.nextDouble();
    }

    public void xuat() {
        System.out.println("Ten san pham: " + tenSp);
        System.out.println("Don gia: " + donGia);
        System.out.println("Giam gia: " + giamGia);
        System.out.println("Thue nhap khau: " + getThueNhapKhau());
    }

    public static void main(String[] args) {
        baitap62java sp = new baitap62java();
        sp.nhap();
        sp.xuat();
    }
}
