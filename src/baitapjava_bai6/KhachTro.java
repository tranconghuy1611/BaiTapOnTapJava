package baitapjava_bai6;

import java.util.Date;
import java.util.Scanner;

public class KhachTro extends Nguoi {
	// thuoc tinh
	private int soNgayTro_317;
	private String loaiPhong_317;
	private double giaPhong_317;

	public KhachTro() {

	}

	public KhachTro(String hoTen, int CMND, int soNgayTro, String loaiPhong, double giaPhong) {
		this.hoTen_317 = hoTen;
		this.CMND_317 = CMND;
		this.soNgayTro_317 = soNgayTro;
		this.loaiPhong_317 = loaiPhong;
		this.giaPhong_317 = giaPhong;
	}

        public int getSoNgayTro_317() {
            return soNgayTro_317;
        }

        public void setSoNgayTro_317(int soNgayTro_317) {
            this.soNgayTro_317 = soNgayTro_317;
        }

        public String getLoaiPhong_317() {
            return loaiPhong_317;
        }

        public void setLoaiPhong_317(String loaiPhong_317) {
            this.loaiPhong_317 = loaiPhong_317;
        }

        public double getGiaPhong_317() {
            return giaPhong_317;
        }

        public void setGiaPhong_317(double giaPhong_317) {
            this.giaPhong_317 = giaPhong_317;
        }

        public String getHoTen_317() {
            return hoTen_317;
        }

        public void setHoTen_317(String hoTen_317) {
            this.hoTen_317 = hoTen_317;
        }

        public Date getNgaySinh_317() {
            return ngaySinh_317;
        }

        public void setNgaySinh_317(Date ngaySinh_317) {
            this.ngaySinh_317 = ngaySinh_317;
        }

        public int getCMND_317() {
            return CMND_317;
        }

        public void setCMND_317(int CMND_317) {
            this.CMND_317 = CMND_317;
        }

	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);

		System.out.print("\tNhap so ngay tro: ");
		soNgayTro_317 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap loai phong: ");
		loaiPhong_317 = sc.nextLine();
		System.out.print("\tNhap gia phong: ");
		giaPhong_317 = sc.nextDouble();
		sc.nextLine();
	}

	public void hienThiThongTin() {
		super.hienThiThongTin();

		System.out.println("\tSo ngay tro: " + soNgayTro_317);
		System.out.println("\tLoai phong: " + loaiPhong_317);
		System.out.println("\tGia phong: " + giaPhong_317);
	}
}
