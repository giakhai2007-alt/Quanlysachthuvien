package tuan10;

import java.util.ArrayList;
import java.util.Scanner;

// Yêu cầu 3: quản lý danh sách sách (thêm, xóa, cập nhật, thống kê theo loại)
public class DSSach {
    private ArrayList<Sach> danhSach = new ArrayList<>();

    private Sach timTheoMa(String ma) {
        for (Sach s : danhSach) {
            if (s.getMaSach().equalsIgnoreCase(ma)) return s;
        }
        return null;
    }

    // Thêm mới (không cho trùng mã)
    public boolean them(Sach s) {
        if (timTheoMa(s.getMaSach()) != null) {
            System.out.println("Mã sách " + s.getMaSach() + " đã tồn tại, không thêm được.");
            return false;
        }
        danhSach.add(s);
        System.out.println("Đã thêm sách " + s.getMaSach());
        return true;
    }

    // Xóa theo mã
    public boolean xoa(String ma) {
        Sach s = timTheoMa(ma);
        if (s == null) {
            System.out.println("Không tìm thấy sách có mã " + ma);
            return false;
        }
        danhSach.remove(s);
        System.out.println("Đã xóa sách " + ma);
        return true;
    }

    // Cập nhật theo mã: nhập lại thông tin, giữ nguyên mã sách
    public boolean capNhat(String ma, Scanner sc) {
        Sach s = timTheoMa(ma);
        if (s == null) {
            System.out.println("Không tìm thấy sách có mã " + ma);
            return false;
        }
        String maCu = s.getMaSach();
        System.out.println("Nhập thông tin mới cho sách " + maCu + ":");
        s.nhap(sc);
        s.setMaSach(maCu);
        System.out.println("Đã cập nhật sách " + maCu);
        return true;
    }

    public void xuat() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sách rỗng.");
            return;
        }
        for (Sach s : danhSach) s.xuat();
    }

    // Thống kê theo loại sách: số đầu sách, tổng số lượng, tổng thành tiền
    public void thongKe() {
        int dauGK = 0, slGK = 0, dauTK = 0, slTK = 0;
        double tienGK = 0, tienTK = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa) {
                dauGK++;
                slGK += s.getSoLuong();
                tienGK += s.tinhThanhTien();
            } else if (s instanceof SachThamKhao) {
                dauTK++;
                slTK += s.getSoLuong();
                tienTK += s.tinhThanhTien();
            }
        }
        System.out.println("=== THỐNG KÊ THEO LOẠI SÁCH ===");
        System.out.println("Sách giáo khoa: " + dauGK + " đầu sách, " + slGK
                + " cuốn, tổng thành tiền " + String.format("%,.0f", tienGK));
        System.out.println("Sách tham khảo: " + dauTK + " đầu sách, " + slTK
                + " cuốn, tổng thành tiền " + String.format("%,.0f", tienTK));
    }
}