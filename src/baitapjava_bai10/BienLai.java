package baitapjava_bai10;

import java.util.Scanner;

public class BienLai extends KhachHang {
	private int chiSoMoi_317;
	private int chiSoCu_317;
	private double tien_317;
	public BienLai() {

	}

	public BienLai(int chiSoMoi, int chiSoCu, double tien) {
		this.chiSoMoi_317 = chiSoMoi;
		this.chiSoCu_317 = chiSoCu;
		this.tien_317 = tien;
	}

	public BienLai(String tenChuHo, int chiSoMoi, int chiSoCu, double tien) {
		this.tenChuHo_317 = tenChuHo;
		this.chiSoMoi_317 = chiSoMoi;
		this.chiSoCu_317 = chiSoCu;
		this.tien_317 = tien;
	}

	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);
		System.out.print("\tNhap chi so moi: ");
		chiSoMoi_317 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap chi so cu: ");
		chiSoCu_317 = sc.nextInt();
		sc.nextLine();
		tien_317 = (chiSoMoi_317 - chiSoCu_317) * 750;
	}

	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tChi so moi: " + chiSoMoi_317);
		System.out.println("\tChi so cu: " + chiSoCu_317);
		System.out.println("\tTien: : " + tien_317);
	}
}
