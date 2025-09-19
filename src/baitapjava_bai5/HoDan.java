package baitapjava_bai5;

import java.util.Date;
import java.util.Scanner;

public class HoDan extends Nguoi {
	private int soNguoi_317;
	private int soNha_317;
	private Nguoi[] list_317;

	public HoDan() {
		list_317 = new Nguoi[10];
	}

        public int getSoNguoi_317() {
            return soNguoi_317;
        }

        public void setSoNguoi_317(int soNguoi_317) {
            this.soNguoi_317 = soNguoi_317;
        }

        public int getSoNha_317() {
            return soNha_317;
        }

        public void setSoNha_317(int soNha_317) {
            this.soNha_317 = soNha_317;
        }

        public Nguoi[] getList_317() {
            return list_317;
        }

        public void setList_317(Nguoi[] list_317) {
            this.list_317 = list_317;
        }

	public HoDan(String hoTen, Date ngaySinh, String ngheNghiep, int soNguoi, int soNha) {
		super(hoTen, ngaySinh, ngheNghiep);
		this.soNguoi_317 = soNguoi;
		this.soNha_317 = soNha;
	}

	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap so nguoi: ");
		soNguoi_317 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap so nha: ");
		soNha_317 = sc.nextInt();
		sc.nextLine();
		System.out.println("\tNhap thong tin cho tung nguoi trong ho:");
		for (int i = 0; i < soNguoi_317; i++) {
			System.out.println("Nguoi thu " + (i + 1) + " la:");
			list_317[i] = new Nguoi();
			list_317[i].nhapThongTin(sc);
		}
	}

	public void hienThiThongTin() {
		System.out.println("\tSo nguoi: " + soNguoi_317);
		System.out.println("\tSo nha: " + soNha_317);
		System.out.println("\tThong tin cua tung nguoi trong gia dinh:");
		for (int i = 0; i < soNguoi_317; i++) {
			System.out.println("Nguoi thu " + (i + 1) + " la:");
			list_317[i].hienThiThongTin();
		}
	}

        
}
