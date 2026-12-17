package chuong2;

public class baitap7java {
    // b1 khai báo thuộc tính
    private String ten;
    private double Diem;
    //b2 tao ham so 
    public baitap7java() { // hamtao khong tham so
        ten = "";
        Diem= 0;
    }
    //ham tao co tham so
    public baitap7java(String ten, double Diem) {
        this.ten = ten;
        this.Diem = Diem;
    }
     // b3 tạo gitter và setter
    public String getTen() {
        return ten;
    }
    public double getDiem() {
        return Diem;
    }

    public void setten(String ten) {
        this.ten = ten;
    }
  public void setDiem(double diem) {
        if(diem < 0 || diem >10){
            System.out.println("Diem nhap ko hop le tu 0 den 10");
        }
        else{
            Diem = diem;
        }
    }

        public static void main(String[] args) {
        //Tạo đối tượng
        baitap7java e1 = new baitap7java();
        e1.setDiem(8);
        System.out.println(e1.getDiem());
    

    }
}

