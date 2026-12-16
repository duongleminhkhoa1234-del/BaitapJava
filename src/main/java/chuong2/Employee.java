package chuong2;

import java.util.Scanner;

public class Employee {
    private static final Scanner INPUT = new Scanner(System.in);

    private String hoTen;
    private String cccd;

    public Employee() {
        this("", "");
    }

    public Employee(String hoTen, String cccd) {
        this.hoTen = hoTen;
        this.cccd = cccd;
    }

    public void nhap() {
        System.out.print("Nhập họ tên: ");
        hoTen = INPUT.nextLine();
        System.out.print("Nhập căn cước công dân: ");
        cccd = INPUT.nextLine();
    }

    public void xuat() {
        System.out.println("Họ tên: " + hoTen);
        System.out.println("Căn cước công dân: " + cccd);
    }
}
