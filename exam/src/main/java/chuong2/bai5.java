package chuong2;

import java.util.Scanner;

public class bai5 {
    static class HCN {
        Scanner sc = new Scanner(System.in);
        int chieuDai,chieuRong;
        public HCN(){
            this.chieuDai=0;
            this.chieuRong=0;
        }
        public HCN(int dai,int rong){
            this.chieuDai=dai;
            this.chieuRong=rong;
        }
        void nhap_HCN(){
            System.out.print("Nhap chieu dai:");
            chieuDai=sc.nextInt();
            System.out.print("Nhap chieu rong:");
            chieuRong=sc.nextInt();
        }
        void xuat(){
            System.out.println("Chieu dai: "+chieuDai);
            System.out.println("Chieu rong: "+chieuRong);
            System.out.println("Dien tich HCN: "+dtHCN());
        }
        int dtHCN(){
            return chieuDai*chieuRong;
        }
        void isSquare(){
            if(chieuDai==chieuRong){
                System.out.println("Ban Vua Nhap Hinh Vuong.");
            }else{
                System.out.println("Ban Vua Nhap Hinh Chu Nhat.");
            }
        }
    }
    public static void main(String[] args) {
        HCN hcn = new HCN();
        hcn.nhap_HCN();
        hcn.isSquare();
        hcn.xuat();
    }
}
