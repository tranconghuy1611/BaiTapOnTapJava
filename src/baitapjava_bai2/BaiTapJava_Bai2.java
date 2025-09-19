/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package baitapjava_bai2;

import java.text.ParseException;
import java.util.Scanner;

/**
 *
 * @author LOQ
 */
public class BaiTapJava_Bai2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws ParseException {
        Scanner sc_317 =new Scanner(System.in);
        QuanLyCanBo qlcb_317=new QuanLyCanBo();
        qlcb_317.nhapDanhSach(sc_317);
        System.out.println("Nhap ten can bo can tim");
        String hoten_317=sc_317.nextLine();
        qlcb_317.TimKiemTenCB(hoten_317);
    }
    
}
