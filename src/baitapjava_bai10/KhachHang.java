package baitapjava_bai10;

import java.util.Scanner;

public class KhachHang {
	protected String tenChuHo_317;
	protected int soNha_317;
	protected String maCongTo_317;


	public KhachHang() {

	}

	public KhachHang(String tenChuHo, int soNha, String maCongTo) {
		this.tenChuHo_317 = tenChuHo;
		this.soNha_317 = soNha;
		this.maCongTo_317 = maCongTo;
	}

	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ten chu ho: ");
		tenChuHo_317 = sc.nextLine();
		System.out.print("\tNhap so nha: ");
		soNha_317 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap ma cong to: ");
		maCongTo_317 = sc.nextLine();
	}

	public void hienThiThongTin() {
		System.out.println("\tTen chu ho: " + tenChuHo_317);
		System.out.println("\tSo nha: " + soNha_317);
		System.out.println("\tMa cong to: " + maCongTo_317);
	}
}
