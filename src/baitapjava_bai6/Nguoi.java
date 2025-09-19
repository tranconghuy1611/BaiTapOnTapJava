package baitapjava_bai6;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Nguoi {
	protected String hoTen_317;
	protected Date ngaySinh_317;
	protected int CMND_317;

	public Nguoi() {

	}
	public Nguoi(String hoTen, Date ngaySinh, int CMND) {
		this.hoTen_317 = hoTen;
		this.ngaySinh_317 = ngaySinh;
		this.CMND_317 = CMND;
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

        public int getCMND_317() {
            return CMND_317;
        }

        public void setCMND_317(int CMND_317) {
            this.CMND_317 = CMND_317;
        }
        
	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ho ten: ");
		hoTen_317 = sc.nextLine();
		System.out.print("\tNhap ngay sinh: ");
		String strDate = sc.nextLine();
		ngaySinh_317 = strToDate(strDate);
		System.out.print("\tNhap CMND: ");
		CMND_317 = sc.nextInt();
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
		System.out.println("\tNgay sinh: " + ngaySinh_317);
		System.out.println("\tCMND: " + CMND_317);
	}

}
