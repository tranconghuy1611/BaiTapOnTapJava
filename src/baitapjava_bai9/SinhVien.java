package baitapjava_bai9;

import java.util.Scanner;

public class SinhVien {
	protected String hoTen_317;
	protected String maSV_317;
	protected String ngaySinh_317;
	protected String lop_317;

	public SinhVien() {

	}

	public SinhVien(String hoTen, String maSV, String ngaySinh, String lop) {
		this.hoTen_317 = hoTen;
		this.maSV_317 = maSV;
		this.ngaySinh_317 = ngaySinh;
		this.lop_317 = lop;
	}

	// ham nhap
	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ho ten: ");
		hoTen_317 = sc.nextLine();

		System.out.print("\tNhap ma sinh vien: ");
		maSV_317 = sc.nextLine();

		System.out.print("\tNhap ngay sinh: ");
		ngaySinh_317 = sc.nextLine();

		System.out.print("\tNhap lop: ");
		lop_317 = sc.nextLine();
	}

	// ham hien thi
	public void hienThiThongTin() {
		System.out.println("\tHo ten: " + hoTen_317);
		System.out.println("\tNgay sinh: " + ngaySinh_317);
		System.out.println("\tMa sinh vien: " + maSV_317);
		System.out.println("\tLop: " + lop_317);
	}
}
