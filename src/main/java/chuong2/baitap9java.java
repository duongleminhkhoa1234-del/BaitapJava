package chuong2;

public class baitap9java {
    public static void main(String[] args) {
        SanPham sp = new SanPham("San pham mau", 150000, 15000);

        System.out.println("Ten ban dau: " + sp.getTenSp());
        sp.setTenSp("San pham da cap nhat");
        sp.setDonGia(180000);
        sp.setGiamGia(20000);

        System.out.println("Ten sau khi cap nhat: " + sp.getTenSp());
        System.out.println("Don gia: " + sp.getDonGia());
        System.out.println("Giam gia: " + sp.getGiamGia());
        sp.xuat();
    }
}
