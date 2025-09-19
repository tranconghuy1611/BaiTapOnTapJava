/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package baitapjava_bai6;

import java.util.Scanner;

/**
 *
 * @author LOQ
 */
public class BaiTapJava_Bai6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc_317 = new Scanner(System.in);
        KhachSan ql_317 = new KhachSan();
	ql_317.nhapDanhSach(sc_317);
	System.out.print("Nhap cmnd cua khach tro can tinh tien: ");
	int cmnd = sc_317.nextInt();
	System.out.println("==> Tong tien la: " + ql_317.tinhTien(cmnd));;
    }
    
}
