package chuong2;

import java.util.Scanner;

public class baitap4java {
    private int x;
    private int y;

    public baitap4java(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int tinhTong() {
        return x + y;
    }

    public static void main(String[] args) {
        Scanner Scanner = new Scanner(System.in);

        System.out.print("Nhập x: ");
        int x = Scanner.nextInt();
        System.out.print("Nhập y: ");
        int y = Scanner.nextInt();

        baitap4java phepTinh = new baitap4java(x, y);
        System.out.println("Tổng hai số là: " + phepTinh.tinhTong());
    }
}
