package chuong2;

public class baitap10java {
private String maSinhVien;
    private String hoTen;
    private int tuoi;
    private double diemTrungBinh;
public baitap10java() {
    }
    public baitap10java(String maSinhVien, String hoTen, int tuoi, double diemTrungBinh) {
        this.maSinhVien = maSinhVien;
        this.hoTen = hoTen;
        setTuoi(tuoi);
        setDiemTrungBinh(diemTrungBinh);
    }
     public String getMaSinhVien() { return maSinhVien; }
    public void setMaSinhVien(String maSinhVien) { this.maSinhVien = maSinhVien; }
    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }
    public int getTuoi() { return tuoi; }
    public double getDiemTrungBinh() { return diemTrungBinh; }

    public void setTuoi(int tuoi) {
        if (tuoi >= 18 && tuoi <= 100) {
            this.tuoi = tuoi;
        } else {
            System.out.println("Loi: Tuoi phai tu 18 den 100!");
        }
    }

    public void setDiemTrungBinh(double diemTrungBinh) {
        if (diemTrungBinh >= 0.0 && diemTrungBinh <= 10.0) {
            this.diemTrungBinh = diemTrungBinh;
        } else {
            System.out.println("Loi: Diem phai tu 0 den 10!");
        }
    }

    public String xepLoaiHocLuc() {
        if (diemTrungBinh >= 8.0) return "Gioi";
        if (diemTrungBinh >= 6.5) return "Kha";
        if (diemTrungBinh >= 5.0) return "Trung binh";
        return "Yeu";
    }

    public void hienThiThongTin() {
        System.out.println("Ma SV: " + maSinhVien);
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Tuoi: " + tuoi);
        System.out.println("Diem TB: " + diemTrungBinh);
        System.out.println("Hoc luc: " + xepLoaiHocLuc());
    }

    public static void main(String[] args) {
        baitap10java sv = new baitap10java("501260008", "Duong Le Minh Khoa", 19, 8.5);
        sv.hienThiThongTin();
    }
}

