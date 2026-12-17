package chuong2;

public class baitap92java {
 private String tenSp;
    private double donGia, giamGia;
public baitap92java(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;

}
public baitap92java(String tenSp, double donGia) {
        this(tenSp, donGia, 0);
}
public String getTenSp() { return tenSp; }
    public void setTenSp(String tenSp) { this.tenSp = tenSp; }
    public double getDonGia() { return donGia; }
    public void setDonGia(double donGia) { this.donGia = donGia; }
    public double getGiamGia() { return giamGia; }
    public void setGiamGia(double giamGia) { this.giamGia = giamGia; }

    private double getThueNhapKhau() { return donGia * 0.1; }

    public void xuat() {
        System.out.println("Ten san pham: " + tenSp);
        System.out.println("Don gia: " + donGia);
        System.out.println("Giam gia: " + giamGia);
        System.out.println("Thue nhap khau: " + getThueNhapKhau());
    }

    public static void main(String[] args) {
        new baitap92java("Laptop", 15000000, 500000).xuat();
        new baitap92java("Chuot", 200000).xuat();
    }
}
