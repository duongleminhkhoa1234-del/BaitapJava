package chuong2;

import java.util.Scanner;

public class baitap5java {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập tên sinh viên: ");
        String ten = scanner.nextLine();
        System.out.print("Nhập điểm Toán: ");
        double diemToan = scanner.nextDouble();
        System.out.print("Nhập điểm Hóa: ");
        double diemHoa = scanner.nextDouble();

        Student student = new Student(ten, diemToan, diemHoa);
        System.out.println("Điểm trung bình của " + ten + " là: "
                + student.tinhDiemTrungBinh());
    }
}

class Student {
    private String ten;
    private double diemToan;
    private double diemHoa;

    public Student(String ten, double diemToan, double diemHoa) {
        this.ten = ten;
        this.diemToan = diemToan;
        this.diemHoa = diemHoa;
    }

    public double tinhDiemTrungBinh() {
        return (diemToan + diemHoa) / 2.0;
    }
}
