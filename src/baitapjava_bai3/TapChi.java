/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baitapjava_bai3;


/**
 *
 * @author LOQ
 */
public class TapChi extends TaiLieu{
    private String SoPhatHang_317;
    private int ThangPhatHang_317;

    public TapChi(String MaTaiLieu_317, String TenNhaXuatBan_317, int SoBanPhatHang_317) {
        super(MaTaiLieu_317, TenNhaXuatBan_317, SoBanPhatHang_317);
    }

    public TapChi() {
    }

    public String getSoPhatHang_317() {
        return SoPhatHang_317;
    }

    public void setSoPhatHang_317(String SoPhatHang_317) {
        this.SoPhatHang_317 = SoPhatHang_317;
    }

    public int getThangPhatHang_317() {
        return ThangPhatHang_317;
    }

    public void setThangPhatHang_317(int ThangPhatHang_317) {
        this.ThangPhatHang_317 = ThangPhatHang_317;
    }

    @Override
  public void Nhap() {
	super.Nhap();
        sc.nextLine();
	System.out.print("\tNhap so phat hanh: ");
	SoPhatHang_317 = sc.nextLine();
	System.out.print("\tNhap thang phat hanh: ");
	ThangPhatHang_317 = sc.nextInt();
	sc.nextLine();
	}

    @Override
	public void HienThiThongTin() {
	super.HienThiThongTin();
	System.out.println("\tSo phat hanh: " +SoPhatHang_317);
	System.out.println("\tThang phat hanh: " + ThangPhatHang_317);
	}
    
    
}
