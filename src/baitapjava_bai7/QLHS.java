package baitapjava_bai7;

import java.util.ArrayList;
import java.util.Scanner;

public class QLHS {
	private ArrayList<HocSinh> dshs_317;

	public QLHS() {
		dshs_317 = new ArrayList<HocSinh>(10);
	}

	public void themHS(HocSinh hs) {
		dshs_317.add(hs);
	}

	public void nhapDanhSachHS(Scanner sc) {
		HocSinh hs;

		System.out.print("Nhap vao so luong hoc sinh: ");
		int n = sc.nextInt();

		System.out.println("Nhap thong tin cho hoc sinh trong danh sach:");
		for (int i = 0; i < n; i++) {
			System.out.println("\tHoc sinh thu " + (i + 1) + " la:");

			hs = new HocSinh();
			hs.nhapThongTin(sc);

			themHS(hs);
		}
	}

	public void hienThiDanhSach() {
		int n = dshs_317.size();
		for (int i = 0; i < n; i++) {
			System.out.println("\tHoc sinh thu " + (i + 1) + " la:");
			dshs_317.get(i).hienThiThongTin();
		}
	}

	public void timKiemThongTin(int nam, String que) {
		for (HocSinh hs : dshs_317) {
			if ((hs.getNgaySinh().getYear() + 1900 == nam) && (que.equals(hs.getQueQuan()))) {
				hs.hienThiThongTin();
			}
		}
	}

	public void timKiemThongTin(String lop) {
		for (HocSinh hs : dshs_317) {
			if (lop.equals(hs.getLop_317())) {
				hs.hienThiThongTin();
			}
		}
	}
}
