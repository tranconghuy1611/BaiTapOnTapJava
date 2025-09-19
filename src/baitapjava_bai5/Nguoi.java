package baitapjava_bai5;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Nguoi {
	private String hoTen_317;
	private Date ngaySinh_317;
	private String ngheNghiep_317;

	public Nguoi() {

	}

        public String getHoTen_317() {
            return hoTen_317;
        }

        public void setHoTen_317(String hoTen_317) {
            this.hoTen_317 = hoTen_317;
        }

        public Date getNgaySinh_317() {
            return ngaySinh_317;
        }

        public void setNgaySinh_317(Date ngaySinh_317) {
            this.ngaySinh_317 = ngaySinh_317;
        }

        public String getNgheNghiep_317() {
            return ngheNghiep_317;
        }

        public void setNgheNghiep_317(String ngheNghiep_317) {
            this.ngheNghiep_317 = ngheNghiep_317;
        }

	public Nguoi(String hoTen, Date ngaySinh, String ngheNghiep) {
		this.hoTen_317 = hoTen;
		this.ngaySinh_317 = ngaySinh;
		this.ngheNghiep_317 = ngheNghiep;
	}

	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ho ten: ");
		hoTen_317 = sc.nextLine();
		System.out.print("\tNhap ngay sinh: ");
		String strDate = sc.nextLine();
		ngaySinh_317 = strToDate(strDate);
		System.out.print("\tNhap nghe nghiep: ");
		ngheNghiep_317 = sc.nextLine();
	}

	private Date strToDate(String strDate) {
		Date date = null;

		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

		try {
			date = sdf.parse(strDate);
		} catch (ParseException e) {
			System.out.println("Loi dinh dang ngay thang!");
		}

		return date;
	}

	public void hienThiThongTin() {
		System.out.println("\tHo ten: " + hoTen_317);
		System.out.println("\tNgay sinh: " + dateToString(ngaySinh_317));
		System.out.println("\tNghe nghiep: " + ngheNghiep_317);
	}

	private String dateToString(Date date) {
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

		String strDate = sdf.format(date);

		return strDate;
	}

}
