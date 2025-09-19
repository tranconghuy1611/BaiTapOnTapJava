package baitapjava_bai9;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class TheMuon extends SinhVien {
	// thuoc tinh
	private int soMuon_317;
	private Date ngayMuon_317;
	private Date hanTra_317;
	private String soHieu_317;

	public TheMuon() {

	}

	public TheMuon(int soMuon, Date ngayMuon, String soHieu) {
		this.soMuon_317 = soMuon;
		this.ngayMuon_317 = ngayMuon;
		this.soHieu_317 = soHieu;
	}

        public int getSoMuon_317() {
            return soMuon_317;
        }

        public void setSoMuon_317(int soMuon_317) {
            this.soMuon_317 = soMuon_317;
        }

        public Date getNgayMuon_317() {
            return ngayMuon_317;
        }

        public void setNgayMuon_317(Date ngayMuon_317) {
            this.ngayMuon_317 = ngayMuon_317;
        }

        public Date getHanTra_317() {
            return hanTra_317;
        }

        public void setHanTra_317(Date hanTra_317) {
            this.hanTra_317 = hanTra_317;
        }

        public String getSoHieu_317() {
            return soHieu_317;
        }

        public void setSoHieu_317(String soHieu_317) {
            this.soHieu_317 = soHieu_317;
        }

        public String getHoTen_317() {
            return hoTen_317;
        }

        public void setHoTen_317(String hoTen_317) {
            this.hoTen_317 = hoTen_317;
        }

        public String getMaSV_317() {
            return maSV_317;
        }

        public void setMaSV_317(String maSV_317) {
            this.maSV_317 = maSV_317;
        }

        public String getNgaySinh_317() {
            return ngaySinh_317;
        }

        public void setNgaySinh_317(String ngaySinh_317) {
            this.ngaySinh_317 = ngaySinh_317;
        }

        public String getLop_317() {
            return lop_317;
        }

        public void setLop_317(String lop_317) {
            this.lop_317 = lop_317;
        }

	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);

		System.out.print("\tNhap so muon: ");
		soMuon_317 = sc.nextInt();
		sc.nextLine();

		System.out.print("\tNhap ngay muon: ");
		String strNgayMuon = sc.nextLine();
		ngayMuon_317 = strToDate(strNgayMuon);

		String strNgayTra = "31-12-2020";
		hanTra_317 = strToDate(strNgayTra);

		System.out.println("\tNhap so hieu: ");
		soHieu_317 = sc.nextLine();
	}

	private Date strToDate(String strNgayMuon) {
		Date date = null;

		SimpleDateFormat sdf = new SimpleDateFormat("dd-/MM/yyyy");

		try {
			date = sdf.parse(strNgayMuon);
		} catch (ParseException e) {
			System.out.println("Loi dinh dang ngay thang!");
		}

		return date;
	}

	public void hienThiThongTin() {
		super.hienThiThongTin();

		System.out.println("\tSo phieu muon: " + soMuon_317);
		System.out.println("\tNgay muon: " + ngayMuon_317);
		System.out.println("\tHan tra: " + hanTra_317);
		System.out.println("\tSo hieu: " + soHieu_317);
	}

}
