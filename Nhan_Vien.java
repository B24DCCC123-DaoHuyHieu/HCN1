import java.util.Scanner;

class NhanVien {
    private String maNV;
    private String hoTen;
    private String gioiTinh;
    private String ngaySinh;
    private String diaChi;
    private String maSoThue;
    private String ngayKyHD;

    public NhanVien() {
        this.maNV = "00001";
        this.hoTen = "";
        this.gioiTinh = "";
        this.ngaySinh = "";
        this.diaChi = "";
        this.maSoThue = "";
        this.ngayKyHD = "";
    }


    public void nhap(Scanner sc) {
        this.hoTen = sc.nextLine();
        this.gioiTinh = sc.nextLine();
        this.ngaySinh = sc.nextLine();
        this.diaChi = sc.nextLine();
        this.maSoThue = sc.nextLine();
        this.ngayKyHD = sc.nextLine();
    }

  
    public void in() {
        System.out.printf("%s %s %s %s %s %s %s\n",
                maNV, hoTen, gioiTinh, ngaySinh, diaChi, maSoThue, ngayKyHD);
    }
}

public class Nhan_Vien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        NhanVien nv = new NhanVien();
        nv.nhap(sc);
        nv.in();
    }
}
