package chuong2;

public class baitap72java {
    public static void main(String[] args) {
        baitap62java sp1 = new baitap62java();
        baitap62java sp2 = new baitap62java();

        System.out.println("--- Nhap san pham 1 ---");
        sp1.nhap();
        System.out.println("--- Nhap san pham 2 ---");
        sp2.nhap();

        System.out.println("--- Thong tin san pham co giam gia ---");
        sp1.xuat();
        System.out.println("--- Thong tin san pham khong giam gia ---");
        sp2.xuat();
    }
}

