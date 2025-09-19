/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baitapjava_bai2;

import java.text.ParseException;
import java.util.Date;

/**
 *
 * @author LOQ
 */
public class NhanVien extends CanBo{
    private String CongViec_317;

    public String getCongViec() {
        return CongViec_317;
    }

    public void setCongViec(String CongViec) {
        this.CongViec_317 = CongViec;
    }

    public NhanVien(String HoTen, Date ngaySinh, boolean  gioiTinh, String diaChi) {
        super(HoTen, ngaySinh, gioiTinh, diaChi);
    }

    public NhanVien() {
    }
    @Override
     public void Nhap() throws ParseException{
        super.Nhap();
        System.out.println("Cong viec:");
        this.CongViec_317=sc_317.nextLine();
    }
    @Override
    public void HienThiThongTin(){
        super.HienThiThongTin();
        System.out.println("Cong viec:"+this.CongViec_317);
    }
}
