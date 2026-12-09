package tuan11;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class DSSach {
    private ArrayList<Sach> danhSach = new ArrayList<>();

    private Sach timTheoMa(String ma) {
        for (Sach s : danhSach) {
            if (s.getMaSach().equalsIgnoreCase(ma)) return s;
        }
        return null;
    }

    // ===== Yêu cầu 2: nạp chồng (overload) phương thức themSach() =====

    // Phiên bản 1: thêm một đối tượng Sach đã được tạo sẵn
    public boolean themSach(Sach s) {
        if (timTheoMa(s.getMaSach()) != null) {
            System.out.println("Mã sách " + s.getMaSach() + " đã tồn tại, không thêm được.");
            return false;
        }
        danhSach.add(s);
        System.out.println("Đã thêm sách " + s.getMaSach());
        return true;
    }

    // Phiên bản 2: tạo và thêm SachThamKhao từ thông tin cơ bản + thuế
    public boolean themSach(String maSach, LocalDate ngayNhap, double donGia, int soLuong,
                            String nhaXuatBan, double thue) {
        return themSach(new SachThamKhao(maSach, ngayNhap, donGia, soLuong, nhaXuatBan, thue));
    }

    // Phiên bản 3: tạo và thêm SachGiaoKhoa từ thông tin cơ bản + tình trạng mới/cũ
    public boolean themSach(String maSach, LocalDate ngayNhap, double donGia, int soLuong,
                            String nhaXuatBan, String tinhTrangMoiCu) {
        if (!tinhTrangMoiCu.equalsIgnoreCase("mới") && !tinhTrangMoiCu.equalsIgnoreCase("cũ")) {
            System.out.println("Tình trạng chỉ được là \"mới\" hoặc \"cũ\".");
            return false;
        }
        return themSach(new SachGiaoKhoa(maSach, ngayNhap, donGia, soLuong, nhaXuatBan,
                tinhTrangMoiCu.toLowerCase()));
    }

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

    public boolean capNhat(String ma, Scanner sc) {
        Sach s = timTheoMa(ma);
        if (s == null) {
            System.out.println("Không tìm thấy sách có mã " + ma);
            return false;
        }
        String maCu = s.getMaSach();
        System.out.println("Nhập thông tin mới cho sách " + maCu + ":");
        s.nhap(sc); // đa hình: gọi nhap() của đúng loại sách
        s.setMaSach(maCu);
        System.out.println("Đã cập nhật sách " + maCu);
        return true;
    }

    public void xuat() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sách rỗng.");
            return;
        }
        for (Sach s : danhSach) s.xuat(); // đa hình: gọi xuat() của đúng loại sách
    }

    // ===== Yêu cầu 3: tính tổng tiền của tất cả các cuốn sách =====
    public double tongTien() {
        double tong = 0;
        for (Sach s : danhSach) {
            tong += s.tinhThanhTien(); // đa hình: mỗi loại sách tính theo công thức riêng
        }
        return tong;
    }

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