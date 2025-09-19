package bt1;

public class BT1 {
    public static void main(String[] args) {
        PhanSo ps1_317 = new PhanSo();
        PhanSo ps2_317 = new PhanSo();
        System.out.println("Nhập phân số thứ nhất:");
        ps1_317.nhap();
        System.out.println("Nhập phân số thứ hai:");
        ps2_317.nhap();
        System.out.print("Phân số 1: ");   
        ps1_317.in();
        System.out.print("Phân số 2: ");
        ps2_317.in();
        PhanSo tong = ps1_317.Cong(ps1_317, ps2_317);
        System.out.print("Tổng: ");
        tong.ToiGianPhanSo(tong).in();
        PhanSo hieu = ps1_317.Tru(ps1_317, ps2_317);
        System.out.print("Hiệu: ");
        hieu.ToiGianPhanSo(hieu).in();
        PhanSo tich = ps1_317.Nhan(ps1_317, ps2_317);
        System.out.print("Tích: ");
        tich.ToiGianPhanSo(tich).in();
        PhanSo thuong = ps1_317.Chia(ps1_317, ps2_317);
        System.out.print("Thương: ");
        thuong.ToiGianPhanSo(thuong).in();
        System.out.println("Phân số 1 " + (ps1_317.KiemTraToiGianPhanSo(ps1_317) ? "đã tối giản" : "chưa tối giản"));
        System.out.println("Phân số 2 " + (ps2_317.KiemTraToiGianPhanSo(ps2_317) ? "đã tối giản" : "chưa tối giản"));
    }
}
