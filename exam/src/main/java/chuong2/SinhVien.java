package chuong2;

import java.util.Scanner;

public class SinhVien {
    Scanner sc = new Scanner(System.in);
    int maSV;
    String hoTen;

    public SinhVien() {
        this.maSV = 0;
        this.hoTen = "null";
    }

    void nhap() {
        System.out.print("Ma Sinh Vien:");
        maSV = sc.nextInt();

        sc.nextLine();

        System.out.print("Ho Ten:");
        hoTen = sc.nextLine();
    }

    public SinhVien(int maSV, String hoTen) {
        this.maSV = maSV;
        this.hoTen = hoTen;
    }

    void hienthi() {
        System.out.println("Ma Sinh Vien:" + maSV);
        System.out.print("Ho ten:" + hoTen);
    }

    public static void main(String[] args) {
        SinhVien sv = new SinhVien();
        sv.nhap();
        sv.hienthi();
    }
}
