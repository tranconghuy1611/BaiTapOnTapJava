/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package baitapjava_bai8;

import java.util.Scanner;

/**
 *
 * @author LOQ
 */
public class BaiTapJava_Bai8 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc_317 = new Scanner(System.in);
	QuanLy ql_317 = new QuanLy();
	ql_317.nhapDanhSach(sc_317);
	System.out.println("Danh sach nhung can bo co luong >= 8 trieu la:");
	ql_317.timKiem(8000000);
    }
    
}
