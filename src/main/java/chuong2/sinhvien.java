package chuong2;
 public class sinhvien {
    private int maSV;
    private String hoTen;


    public sinhvien() {
        this.maSV = 0;
        this.hoTen = "";
    }
    public sinhvien(int maSV, String hoTen) {
        this.maSV =  maSV;
        this.hoTen =  hoTen;
    }

    public int getMaSV() { return maSV; }
    public void setMaSV(int maSV) { this.maSV = maSV; }
    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    
    public void hienthi() {
        System.out.println("Mã SV: " + maSV + " | Họ tên: " + hoTen);
    }

    public static void main(String[] args) {
        sinhvien sv1 = new sinhvien();          
        sv1.setMaSV(101);
        sv1.setHoTen("Nguyen Van A");

        sinhvien sv2 = new sinhvien(102, "Tran Thi B"); 

        System.out.println("Truy xuất thuộc tính sv2: " + sv2.getMaSV() + " - " + sv2.getHoTen());

        System.out.println("Thông tin sinh viên:");
        sv1.hienthi();
        sv2.hienthi();
    }
}

