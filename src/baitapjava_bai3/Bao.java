/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baitapjava_bai3;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author LOQ
 */
public class Bao extends TaiLieu{
    private Date NgayPhatHang_317;

    public Bao(String MaTaiLieu_317, String TenNhaXuatBan_317, int SoBanPhatHang_317) {
        super(MaTaiLieu_317, TenNhaXuatBan_317, SoBanPhatHang_317);
    }

    public Bao() {
    }

    public Date getNgayPhatHang() {
        return NgayPhatHang_317;
    }

    public void setNgayPhatHang(Date NgayPhatHang) {
        this.NgayPhatHang_317 = NgayPhatHang;
    }

    @Override
    public void Nhap(){
	super.Nhap();
        sc.nextLine();
        System.out.print("Nhập ngày (dd/MM/yyyy): ");
        String input = sc.nextLine();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        try {
            this.NgayPhatHang_317 = sdf.parse(input);
        } catch (ParseException ex) {
            Logger.getLogger(Bao.class.getName()).log(Level.SEVERE, null, ex);
        }
	}

    @Override
	public void HienThiThongTin() {
	super.HienThiThongTin();
	System.out.println("\tNgay phat hanh: " + NgayPhatHang_317.toString());
	}
    
}
