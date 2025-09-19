package baitapjava_bai8;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLy {
	private ArrayList<CBGV> ds_317;

	public QuanLy() {
		ds_317 = new ArrayList<CBGV>(10);
	}

	public void themCBGV(CBGV canBo) {
		ds_317.add(canBo);
	}

	public void nhapDanhSach(Scanner sc) {
		CBGV canBo;

		System.out.print("Nhap vao so luong can bo: ");
		int n = sc.nextInt();
		sc.nextLine();

		System.out.println("Nhap vao danh sach:");
		for (int i = 0; i < n; i++) {
			System.out.println("Can bo thu " + (i + 1) + " la:");
			canBo = new CBGV();
			canBo.nhapThongTin(sc);
			themCBGV(canBo);
		}
	}

	public void hienThiDanhSach() {
		for (CBGV cb : ds_317) {
			cb.hienThiThongTin();
		}
	}

	// ham tim kiem
	public void timKiem(double luong) {
		for (CBGV cb : ds_317) {
			if (cb.getLuongThucLinh_317() >= luong) {
				cb.hienThiThongTin();
			}
		}
	}
}
