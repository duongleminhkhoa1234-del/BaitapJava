package chuong2;

import java.util.Scanner;

public class baitap6java {
    public static void main(String[] args) {
        HCN hcn = new HCN();
        hcn.nhap_hcn();

        System.out.println("Diện tích hình chữ nhật: " + hcn.dien_tich());
        hcn.isSquare();
    }
}

class HCN {
    private static final Scanner INPUT = new Scanner(System.in);

    int Dai;
    int Rong;

    HCN() {
        this(0, 0);
    }

    HCN(int dai, int rong) {
        this.Dai = dai;
        this.Rong = rong;
    }

    void nhap_hcn() {
        System.out.print("Nhập chiều dài: ");
        Dai = INPUT.nextInt();
        System.out.print("Nhập chiều rộng: ");
        Rong = INPUT.nextInt();
    }

    int dien_tich() {
        return Dai * Rong;
    }

    void isSquare() {
        if (Dai == Rong) {
            System.out.println("Ban Vua Nhap Hinh Vuong");
        } else {
            System.out.println("Ban Vua Nhap Hinh Chu Nhat");
        }
    }
}