package chuong2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class baitap5arjava {
 static Scanner sc = new Scanner(System.in);
    static ArrayList<String> list = new ArrayList<>();
    public static void main(String[] args) {
        menu();
    }

    static void menu() {
        String chon;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Nhap danh sach ho ten");
            System.out.println("2. Xuat danh sach");
            System.out.println("3. Xuat danh sach ngau nhien");
            System.out.println("4. Sap xep giam dan va xuat");
            System.out.println("5. Tim va xoa ho ten");
            System.out.println("6. Ket thuc");
            System.out.print("Chon chuc nang: ");
            chon = sc.nextLine().trim();

            switch (chon) {
                case "1": nhap(); break;
                case "2": xuat(); break;
                case "3": ngaunhien(); break;
                case "4": sapxep(); break;
                case "5": xoa(); break;
                case "6": System.out.println("Ket thuc chuong trinh."); break;
                default: System.out.println("Vui long chon tu 1 den 6.");
            }
        } while (!chon.equals("6"));
    }

    static void nhap() {
        while (true) {
            System.out.print("Nhap ho ten: ");
            list.add(sc.nextLine());

            System.out.print("Nhap tiep? (y/n): ");
            if (sc.nextLine().trim().equalsIgnoreCase("n")) {
                break;
            }
        }
    }

    static void xuat() {
        if (list.isEmpty()) {
            System.out.println("Danh sach rong.");
            return;
        }
        for (String ten : list) {
            System.out.println(ten);
        }
    }

    static void ngaunhien() {
        Collections.shuffle(list);
        xuat();
    }

    static void sapxep() {
        Collections.sort(list);    // tang dan
        Collections.reverse(list); // dao lai thanh giam dan
        xuat();
    }

    static void xoa() {
        System.out.print("Nhap ho ten can xoa: ");
        String ten = sc.nextLine();
        boolean timThay = false;

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equalsIgnoreCase(ten)) {
                list.remove(i);
                timThay = true;
                break;
            }
        }
        System.out.println(timThay ? "Da xoa." : "Khong tim thay.");
    }
}
