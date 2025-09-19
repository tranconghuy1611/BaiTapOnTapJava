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
public class CongNhan extends CanBo{
    private String Bac_317;

    public String getBac() {
        return Bac_317;
    }

    public void setBac(String Bac) {
        this.Bac_317 = Bac;
    }

    public CongNhan(String HoTen, Date ngaySinh, boolean gioiTinh, String diaChi) {
        super(HoTen, ngaySinh, gioiTinh, diaChi);
    }


    public CongNhan() {
    }
    @Override
    public void Nhap() throws ParseException{
        super.Nhap();
        System.out.println("Bac:");
        this.Bac_317=sc_317.nextLine();
    }
    @Override
    public void HienThiThongTin(){
        super.HienThiThongTin();
        System.out.println("Bac:"+this.Bac_317);
    }
    
}
