package baitapjava_bai7;

import java.util.Date;
import java.util.Scanner;

public class HocSinh extends Nguoi {
	private String lop_317;
	private String khoHoc_317;
	private String kyHoc_317;

	public HocSinh() {

	}

	public HocSinh(String hoTen, String lop, String khoaHoc, String kyHoc) {
		this.hoTen_317 = hoTen;
		this.lop_317 = lop;
		this.khoHoc_317 = khoaHoc;
		this.kyHoc_317 = kyHoc;
	}

        public String getLop_317() {
            return lop_317;
        }

        public void setLop_317(String lop_317) {
            this.lop_317 = lop_317;
        }

        public String getKhoHoc_317() {
            return khoHoc_317;
        }

        public void setKhoHoc_317(String khoHoc_317) {
            this.khoHoc_317 = khoHoc_317;
        }

        public String getKyHoc_317() {
            return kyHoc_317;
        }

        public void setKyHoc_317(String kyHoc_317) {
            this.kyHoc_317 = kyHoc_317;
        }

        public String getHoTen() {
            return hoTen_317;
        }

        public void setHoTen(String hoTen) {
            this.hoTen_317 = hoTen;
        }

        public Date getNgaySinh() {
            return ngaySinh_317;
        }

        public void setNgaySinh(Date ngaySinh) {
            this.ngaySinh_317 = ngaySinh;
        }

        public String getQueQuan() {
            return queQuan_317;
        }

        public void setQueQuan(String queQuan) {
            this.queQuan_317 = queQuan;
        }

	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);
		System.out.print("\tNhap lop: ");
		lop_317 = sc.nextLine();
		System.out.print("\tNhap khoa hoc: ");
		khoHoc_317 = sc.nextLine();
		System.out.print("\tNhap ky hoc: ");
		kyHoc_317 = sc.nextLine();
	}

	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tLop: " + lop_317);
		System.out.println("\tKhoa hoc: " + khoHoc_317);
		System.out.println("\tKy hoc: " + kyHoc_317);
	}
}
