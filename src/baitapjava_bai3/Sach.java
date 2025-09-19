/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baitapjava_bai3;

import java.text.ParseException;

/**
 *
 * @author LOQ
 */
public class Sach extends TaiLieu{
    private String TenTacGia_317;
    private int SoTrang_317;

    public Sach(String TenTacGia_317, int SoTrang_317, String MaTaiLieu_317, String TenNhaXuatBan_317, int SoBanPhatHang_317) {
        super(MaTaiLieu_317, TenNhaXuatBan_317, SoBanPhatHang_317);
        this.TenTacGia_317 = TenTacGia_317;
        this.SoTrang_317 = SoTrang_317;
    }

    public Sach() {
    }

    public String getTenTacGia_317() {
        return TenTacGia_317;
    }

    public void setTenTacGia_317(String TenTacGia_317) {
        this.TenTacGia_317 = TenTacGia_317;
    }

    public int getSoTrang_317() {
        return SoTrang_317;
    }

    public void setSoTrang_317(int SoTrang_317) {
        this.SoTrang_317 = SoTrang_317;
    }

    @Override
    public void Nhap(){
	super.Nhap();
        sc.nextLine();
	System.out.print("\tNhap tac gia: ");
	TenTacGia_317 = sc.nextLine();
	System.out.print("\tNhap so trang: ");
	SoTrang_317 = sc.nextInt();
	sc.nextLine();
	}

    @Override
	public void HienThiThongTin() {
	super.HienThiThongTin();
	System.out.println("\ttac gia: " + TenTacGia_317);
	System.out.println("\tSo trang: " + SoTrang_317);
	}

     
}
