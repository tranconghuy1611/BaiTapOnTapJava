/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baitapjava_bai4;

import java.util.Scanner;

/**
 *
 * @author LOQ
 */
public class ThiSinh {

	protected int soBD_317;
	protected String hoTen_317;
	protected String diaChi_317;
	protected String dienUuTien_317;
        protected Scanner sc=new Scanner(System.in);

	public ThiSinh() {

	}

        public ThiSinh(int soBD_317, String hoTen_317, String diaChi_317, String dienUuTien_317) {
            this.soBD_317 = soBD_317;
            this.hoTen_317 = hoTen_317;
            this.diaChi_317 = diaChi_317;
            this.dienUuTien_317 = dienUuTien_317;
        }

        public int getSoBD_317() {
            return soBD_317;
        }

        public void setSoBD_317(int soBD_317) {
            this.soBD_317 = soBD_317;
        }

        public String getHoTen_317() {
            return hoTen_317;
        }

        public void setHoTen_317(String hoTen_317) {
            this.hoTen_317 = hoTen_317;
        }

        public String getDiaChi_317() {
            return diaChi_317;
        }

        public void setDiaChi_317(String diaChi_317) {
            this.diaChi_317 = diaChi_317;
        }

        public String getDienUuTien_317() {
            return dienUuTien_317;
        }

        public void setDienUuTien_317(String dienUuTien_317) {
            this.dienUuTien_317 = dienUuTien_317;
        }

        public Scanner getSc() {
            return sc;
        }

        public void setSc(Scanner sc) {
            this.sc = sc;
        }



	public void nhapThongTin() {
		System.out.print("\tNhap so bao danh: ");
		soBD_317 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap ho ten: ");
		hoTen_317 = sc.nextLine();
		System.out.print("\tNhap dia chi: ");
		diaChi_317 = sc.nextLine();
		System.out.print("\tNhap dien uu tien: ");
		dienUuTien_317 = sc.nextLine();
	}

	public void hienThiThongTin() {
		System.out.println("\tSo bao danh: " + soBD_317);
		System.out.println("\tHo ten: " + hoTen_317);
		System.out.println("\tDia chi: " + diaChi_317);
		System.out.println("\tDien uu tien: " + dienUuTien_317);
	}

}
