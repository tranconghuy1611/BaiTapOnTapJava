/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baitapjava_bai2;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author LOQ
 */
public class QuanLyCanBo {
    private ArrayList<CanBo> dscb_317;

    public QuanLyCanBo() {
        dscb_317=new ArrayList<CanBo>();
    }
   public void themCB(CanBo cb){
     dscb_317.add(cb);
   }
   public void nhapDanhSach(Scanner sc_317) throws ParseException {
		CanBo cb_317;
		System.out.print("Nhap vao so luong can bo: ");
		int n_317 = sc_317.nextInt();
		sc_317.nextLine();
		System.out.println("Nhap thong tin chi tiet:");
		for (int i = 0; i < n_317; i++) {
			System.out.println("Lan nhap thu " + (i + 1) + ":");
			System.out.print("Chon can bo (1:KySu; 2:NhanVien;3:CongNhan): ");
			int chon = sc_317.nextInt();
			sc_317.nextLine();
			cb_317 = new CanBo();
			switch (chon) {
			case 1:
				cb_317 = new KySu();
				break;
			case 2:
				cb_317 = new NhanVien();
				break;
			case 3:
				cb_317 = new CongNhan();
				break;

			default:
				cb_317 = new KySu();
				break;
			}

			cb_317.Nhap();
			themCB(cb_317);
		}
	}
   public void TimKiemTenCB(String Hoten){
    for(CanBo cb: dscb_317){
        if(Hoten.equals(cb.getHoTen())){
            cb.HienThiThongTin();
        }
    }
   }
}
