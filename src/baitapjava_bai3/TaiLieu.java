/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baitapjava_bai3;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Scanner;

/**
 *
 * @author LOQ
 */
public class TaiLieu {
    protected String MaTaiLieu_317;
    protected String TenNhaXuatBan_317;
    protected int SoBanPhatHang_317;
    protected Scanner sc=new Scanner(System.in);
    public TaiLieu(String MaTaiLieu_317, String TenNhaXuatBan_317, int SoBanPhatHang_317) {
        this.MaTaiLieu_317 = MaTaiLieu_317;
        this.TenNhaXuatBan_317 = TenNhaXuatBan_317;
        this.SoBanPhatHang_317 = SoBanPhatHang_317;
    }
    
    public TaiLieu() {
    }

    public String getMaTaiLieu_317() {
        return MaTaiLieu_317;
    }

    public void setMaTaiLieu_317(String MaTaiLieu_317) {
        this.MaTaiLieu_317 = MaTaiLieu_317;
    }

    public String getTenNhaXuatBan_317() {
        return TenNhaXuatBan_317;
    }

    public void setTenNhaXuatBan_317(String TenNhaXuatBan_317) {
        this.TenNhaXuatBan_317 = TenNhaXuatBan_317;
    }

    public int getSoBanPhatHang_317() {
        return SoBanPhatHang_317;
    }

    public void setSoBanPhatHang_317(int SoBanPhatHang_317) {
        this.SoBanPhatHang_317 = SoBanPhatHang_317;
    }
    
    public void Nhap()
    {
        System.out.println("Nhap Ma tai lieu :");
       this.MaTaiLieu_317=sc.nextLine();
        System.out.println("Nhap ten nha xuat ban :");
        this.TenNhaXuatBan_317=sc.nextLine();
        System.out.println("Nhap So ban phat hanh :");
        this.SoBanPhatHang_317=sc.nextInt();
     }
    public void HienThiThongTin() {
    System.out.println(" THÔNG TIN TAI LIEU ");
    System.out.println("Ma Tai Lieu   : " + this.MaTaiLieu_317);
    System.out.println("Ten nha xuat ban: " +this.TenNhaXuatBan_317);
    System.out.println("so ban phat hanh: " + this.SoBanPhatHang_317);
}
}
