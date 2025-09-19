package baitapjava_bai6;

import java.util.ArrayList;
import java.util.Scanner;

public class KhachSan {
	private ArrayList<KhachTro> ds_317;
        
	public KhachSan() {
		ds_317 = new ArrayList<KhachTro>(10);
	}

	public void themKhachTro(KhachTro kt) {
		ds_317.add(kt);
	}

	public void nhapDanhSach(Scanner sc) {
		KhachTro khach;

		System.out.print("Nhap vao so luong khach: ");
		int n = sc.nextInt();
		sc.nextLine();

		System.out.println("Nhap vao thong tin khach tro:");
		for (int i = 0; i < n; i++) {
			System.out.println("Khach tro thu " + (i + 1) + " la:");
			khach = new KhachTro();
			khach.nhapThongTin(sc);
			themKhachTro(khach);
		}
	}

	public void hienThiDanhSach() {
		for (KhachTro khach : ds_317) {
			khach.hienThiThongTin();
		}
	}

	public double tinhTien(int CMND) {
		double tien = 0;

		for (KhachTro khach : ds_317) {
			if (khach.getCMND_317() == CMND) {
				tien = khach.getSoNgayTro_317() * khach.getGiaPhong_317();
			}
		}

		return tien;
	}
}
