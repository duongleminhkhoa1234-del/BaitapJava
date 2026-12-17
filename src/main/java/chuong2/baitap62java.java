package chuong2;

import java.util.Scanner;

public class baitap62java {
    private static final Scanner INPUT = new Scanner(System.in);

    public String tenSp;
    public double donGia;
    public double giamGia;
    public baitap62java() {
        this.tenSp = "";
        this.donGia = 0.0;
        this.giamGia = 0.0;
    }

    public baitap62java(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }
    public double getThueNhapKhau() {
        return donGia * 0.1;
    }

    public void nhap() {
        System.out.print("Nhap ten san pham: ");
        tenSp = INPUT.nextLine();
        System.out.print("Nhap don gia: ");
        donGia = INPUT.nextDouble();
        System.out.print("Nhap giam gia: ");
        giamGia = INPUT.nextDouble();
        INPUT.nextLine();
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

