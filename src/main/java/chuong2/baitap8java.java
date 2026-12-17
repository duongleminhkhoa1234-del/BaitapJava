package chuong2;

public class baitap8java {
    public static void main(String[] args) {
        SanPham sp1 = new SanPham("San pham co giam gia", 100000, 10000);
        SanPham sp2 = new SanPham("San pham khong giam gia", 200000);

        System.out.println("--- Thong tin san pham co giam gia ---");
        sp1.xuat();
        System.out.println("--- Thong tin san pham khong giam gia ---");
        sp2.xuat();
    }
}
