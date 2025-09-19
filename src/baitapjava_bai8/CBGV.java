package baitapjava_bai8;

import java.util.Scanner;

public class CBGV extends Nguoi {
	private double luongCung_317;
	private double thuong_317;
	private double phat_317;
	private double luongThucLinh_317;

	public CBGV() {

	}

        public double getLuongCung_317() {
            return luongCung_317;
        }

        public void setLuongCung_317(double luongCung_317) {
            this.luongCung_317 = luongCung_317;
        }

        public double getThuong_317() {
            return thuong_317;
        }

        public void setThuong_317(double thuong_317) {
            this.thuong_317 = thuong_317;
        }

        public double getPhat_317() {
            return phat_317;
        }

        public void setPhat_317(double phat_317) {
            this.phat_317 = phat_317;
        }

        public double getLuongThucLinh_317() {
            return luongThucLinh_317;
        }

        public void setLuongThucLinh_317(double luongThucLinh_317) {
            this.luongThucLinh_317 = luongThucLinh_317;
        }

        public String getHoTen() {
            return hoTen_317;
        }

        public void setHoTen(String hoTen) {
            this.hoTen_317 = hoTen;
        }

        public String getNgaySinh() {
            return ngaySinh_317;
        }

        public void setNgaySinh(String ngaySinh) {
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

		System.out.print("\tNhap luong cung: ");
		luongCung_317 = sc.nextDouble();
		sc.nextLine();

		System.out.print("\tNhap thuong: ");
		thuong_317 = sc.nextDouble();
		sc.nextLine();

		System.out.print("\tNhap phat: ");
		phat_317 = sc.nextDouble();
		sc.nextLine();

		// tinh luong
		luongThucLinh_317 = luongCung_317 + thuong_317 - phat_317;
	}

	public void hienThiThongTin() {
		super.hienThiThongTin();

		System.out.println("\tLuong cung: " + luongCung_317);
		System.out.println("\tThuong: " + thuong_317);
		System.out.println("\tPhat: " + phat_317);
		System.out.println("\tLuong thuc linh: " + luongThucLinh_317);
	}

}
