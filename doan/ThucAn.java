package DoAn.Classchinh;

import java.util.Scanner;

public class ThucAn extends MonAn {
    private boolean coThit;
    private boolean coTinhBot;

    public ThucAn() {
        super();
    }

    public ThucAn(String maSP, String tenSP, double giaBan, String soLuong, boolean coThit, boolean coTinhBot) {
        super(maSP, tenSP, giaBan, soLuong);
        this.coThit = coThit;
        this.coTinhBot = coTinhBot;
    }

    // GetSet
    public boolean isCoThit() {
        return coThit;
    }

    public void setCoThit(boolean coThit) {
        this.coThit = coThit;
    }

    public boolean isCoTinhBot() {
        return coTinhBot;
    }

    public void setCoTinhBot(boolean coTinhBot) {
        this.coTinhBot = coTinhBot;
    }

    @Override
    public void hienThiThongTin() {
        System.out.println("== Thức ăn ==");
        System.out.println("Mã SP" + getMaSP());
        System.out.println("Tên SP" + getTenSP());
        System.out.println("Giá Bán" + getGiaBan());
        System.out.println("Số Lượng" + getSoLuong());
        System.out.println("Có thịt" + (coThit ? "Có" : "Không"));
        System.out.println("Có tinh bột" + (coTinhBot ? "Có" : "Không"));
    }

    @Override
    public double tinhGiaSauKhuyenMai() {
        return getGiaBan() * 0.9;// Giảm 10%
    }

    @Override
    public String getLoaiSanPham() {
        return "Thuc An";
    }
}
