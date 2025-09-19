/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baitapjava_bai2;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

/**
 *
 * @author LOQ
 */
public class CanBo {
    protected String HoTen_317;
    protected Date ngaySinh_317;
    protected boolean gioiTinh_317;
    protected String diaChi_317;   

    public String getHoTen() {
        return HoTen_317;
    }

    public void setHoTen(String HoTen) {
        this.HoTen_317 = HoTen;
    }

    public Date getNgaySinh() {
        return ngaySinh_317;
    }

    public void setNgaySinh(Date ngaySinh) {
        this.ngaySinh_317 = ngaySinh;
    }

    public boolean getGioiTinh() {
        return gioiTinh_317;
    }

    public void setGioiTinh(boolean gioiTinh) {
        this.gioiTinh_317 = gioiTinh;
    }

    public String getDiaChi() {
        return diaChi_317;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi_317 = diaChi;
    }
    public Scanner sc_317=new Scanner(System.in);


    public CanBo(String HoTen, Date ngaySinh, boolean gioiTinh, String diaChi) {
        this.HoTen_317 = HoTen;
        this.ngaySinh_317 = ngaySinh;
        this.gioiTinh_317 = gioiTinh;
        this.diaChi_317 = diaChi;
    }

    public CanBo() {
    }
    public void Nhap() throws ParseException
    {
        System.out.println("Nhap ho Ten :");
        this.HoTen_317 =sc_317.nextLine();
        
        System.out.print("Nhập ngày (dd/MM/yyyy): ");
        String input = sc_317.nextLine();

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        this.ngaySinh_317 = sdf.parse(input);
        System.out.println("gioi tinh (True:nam, false: Nu):");
        this.gioiTinh_317=sc_317.nextBoolean();
        sc_317.nextLine();
        System.out.println("Nhap dia chi :");
        this.diaChi_317 =sc_317.nextLine();
     }
    public void HienThiThongTin() {
    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
    System.out.println(" THÔNG TIN CÁN BỘ ");
    System.out.println("Họ tên   : " + this.HoTen_317);
    System.out.println("Ngày sinh: " + (this.ngaySinh_317 != null ? sdf.format(this.ngaySinh_317) : "Chưa nhập"));
    System.out.println("Giới tính: " + (this.gioiTinh_317 ? "Nam" : "Nữ"));
    System.out.println("Địa chỉ  : " + this.diaChi_317);
}


}
