package chuong2;

import java.util.Scanner;

public class baitap3java {
private static final Scanner INPUT = new Scanner(System.in);
 private String hoTen;
    private String cccd; 
    public baitap3java() {
        this.hoTen = "";
        this.cccd = "";
    }
    public  baitap3java(String hoTen, String cccd) {
        this.hoTen = hoTen;
        this.cccd = cccd;
    }
    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập họ tên: ");
        hoTen = INPUT.nextLine();
        System.out.print("Nhập căn cước công dân: ");
        cccd = INPUT.nextLine();
    }

    public void xuat() {
        System.out.println("Họ tên: " + hoTen);
        System.out.println("Căn cước công dân: " + cccd);
    }
    public static void main(String[] args) {
        baitap3java person = new baitap3java();
        person.nhap();
        person.xuat();
    }
}
