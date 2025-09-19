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
public class KySu extends CanBo{
    private String NganhDaoTao_317;

    public String getNganhDaoTao() {
        return NganhDaoTao_317;
    }

    public void setNganhDaoTao(String NganhDaoTao) {
        this.NganhDaoTao_317 = NganhDaoTao;
    }

    public KySu(String HoTen, Date ngaySinh,boolean gioiTinh, String diaChi) {
        super(HoTen, ngaySinh, gioiTinh, diaChi);
    }

    public KySu() {
    }
    @Override
     public void Nhap() throws ParseException{
        super.Nhap();
        System.out.println("nganh dao tao:");
        this.NganhDaoTao_317=sc_317.nextLine();
    }
    @Override
    public void HienThiThongTin(){
        super.HienThiThongTin();
        System.out.println("nganh dao tao:"+this.NganhDaoTao_317);
    }
}
