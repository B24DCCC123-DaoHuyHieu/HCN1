import java.util.Scanner;

class SinhVien {
    private String maSV;
    private String hoTen;
    private String lop;
    private String ngaySinh;
    private float gpa;

    public SinhVien() {
        this.maSV = "";
        this.hoTen = "";
        this.lop = "";
        this.ngaySinh = "";
        this.gpa = 0;
    }

    public void nhap(Scanner sc) {
        this.maSV = "B20DCCN001";
        this.hoTen = sc.nextLine();
        this.lop = sc.nextLine();
        this.ngaySinh = chuanHoaNgay(sc.nextLine());
        this.gpa = Float.parseFloat(sc.nextLine());
    }

    private String chuanHoaNgay(String ns) {
        String[] parts = ns.split("/");
        String d = parts[0];
        String m = parts[1];
        String y = parts[2];

        if (d.length() == 1)
            d = "0" + d;
        if (m.length() == 1)
            m = "0" + m;

        return d + "/" + m + "/" + y;
    }

    public void in() {
        System.out.printf("%s %s %s %s %.2f\n", maSV, hoTen, lop, ngaySinh, gpa);
    }
}

public class Khai_Bao {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SinhVien sv = new SinhVien();
        sv.nhap(sc);
        sv.in();
    }
}
