/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bt1;

import java.util.Scanner;

/**
 *
 * @author LOQ
 */
public class PhanSo {
    private int tuSo_317;
    private int mauSo_317;

    public PhanSo(int tuSo, int mauSo) {
        this.tuSo_317 = tuSo;
        this.mauSo_317 = mauSo;
    }
    
    public PhanSo() {
    }
    
     public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập tử số: ");
        tuSo_317 = sc.nextInt();
        do {
            System.out.print("Nhập mẫu số (≠ 0): ");
            mauSo_317 = sc.nextInt();
            if (mauSo_317 == 0) {
                System.out.println("Mẫu số phải khác 0! Vui lòng nhập lại.");
            }
        } while (mauSo_317 == 0);
    }
     public void in() {
        if (mauSo_317 == 1) {
            System.out.println(tuSo_317);
        } else if (mauSo_317 == -1) {
            System.out.println(-tuSo_317);
        } else {
            System.out.println(tuSo_317 + "/" + mauSo_317);
        }
    }
    public PhanSo Cong(PhanSo ps1, PhanSo ps2){
        int tu= ps1.tuSo_317 * ps2.mauSo_317 + ps1.mauSo_317 * ps2.tuSo_317;
        int mau = ps1.mauSo_317* ps2.mauSo_317;

        return new PhanSo(tu, mau);
    }
    
    public PhanSo Tru(PhanSo ps1, PhanSo ps2){
        int tu= ps1.tuSo_317 * ps2.mauSo_317 - ps1.mauSo_317 * ps2.tuSo_317;
        int mau = ps1.mauSo_317 * ps2.mauSo_317;
         
        return new PhanSo(tu, mau);
    }
    public PhanSo Nhan(PhanSo ps1, PhanSo ps2){
        int tu= ps1.tuSo_317 * ps2.tuSo_317;
        int mau = ps1.mauSo_317 * ps2.mauSo_317;
         
        return new PhanSo(tu, mau);
    }   
    public PhanSo Chia(PhanSo ps1, PhanSo ps2){
        int tu= ps1.tuSo_317 * ps2.mauSo_317;
        int mau = ps1.mauSo_317 * ps2.tuSo_317;
         
        return new PhanSo(tu, mau);
    }
    
    public int USCLN(int a , int b){
        a = Math.abs(a);
    b = Math.abs(b);

    if (a == 0) return b;
    if (b == 0) return a;

        if(a == b ){
            return a;
        }
        else                                                                                
            if(a > b)
                return USCLN(a-b, b);
            else
                return USCLN(a, b-a);
                
    }
    
    public PhanSo ToiGianPhanSo(PhanSo ps){
        int tu = ps.tuSo_317/USCLN(ps.tuSo_317, ps.mauSo_317);
        int mau = ps.mauSo_317/USCLN(ps.tuSo_317, ps.mauSo_317);
        return new PhanSo(tu, mau);
    }
    
    public boolean KiemTraToiGianPhanSo(PhanSo ps) {
    PhanSo tg = ToiGianPhanSo(ps);
    return ps.tuSo_317 == tg.tuSo_317 && ps.mauSo_317 == tg.mauSo_317;
}

}
