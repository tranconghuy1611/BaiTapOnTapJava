package baitapjava_bai8;

import java.util.Scanner;

public class Nguoi {
	protected String hoTen_317;
	protected String ngaySinh_317;
	protected String queQuan_317;

	public Nguoi() {

	}

	public Nguoi(String hoTen, String ngaySinh, String queQuan) {
		this.hoTen_317 = hoTen;
		this.ngaySinh_317 = ngaySinh;
		this.queQuan_317 = queQuan;
	}

	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ho ten: ");
		hoTen_317 = sc.nextLine();
		System.out.print("\tNhap ngay sinh: ");
		ngaySinh_317 = sc.nextLine();
		System.out.print("\tNhap que quan: ");
		queQuan_317 = sc.nextLine();
	}

	public void hienThiThongTin() {
		System.out.println("\tHo ten: " + hoTen_317);
		System.out.println("\tNgay sinh: " + ngaySinh_317);
		System.out.println("\tQue quan: " + queQuan_317);
	}
}
