package chuong2;

import java.util.Scanner;

public class SanPham {
    private static final Scanner INPUT = new Scanner(System.in);

    private String tenSp;
    private double donGia;
    private double giamGia;

    public SanPham() {
        this("", 0, 0);
    }

    public SanPham(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

    public SanPham(String tenSp, double donGia) {
        this(tenSp, donGia, 0);
    }

    public String getTenSp() {
        return tenSp;
    }

    public void setTenSp(String tenSp) {
        this.tenSp = tenSp;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public double getGiamGia() {
        return giamGia;
    }

    public void setGiamGia(double giamGia) {
        this.giamGia = giamGia;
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

    private double getThueThuNhap() {
        return donGia * 0.1;
    }

    public void xuat() {
        System.out.println("Ten san pham: " + tenSp);
        System.out.println("Don gia: " + donGia);
        System.out.println("Giam gia: " + giamGia);
        System.out.println("Thue thu nhap: " + getThueThuNhap());
    }
}
