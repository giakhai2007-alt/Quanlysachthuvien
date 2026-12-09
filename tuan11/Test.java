package tuan11;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

/*
 * Yêu cầu 1: Tính đa hình trong các bài tuần trước nằm ở:
 *  - Ghi đè (override): tinhThanhTien() (cài đặt từ IThanhTien, mỗi lớp con một công thức),
 *    nhap(Scanner) và xuat() được SachGiaoKhoa, SachThamKhao ghi đè lại từ lớp Sach.
 *  - Nạp chồng (overload): các constructor của Sach, SachGiaoKhoa, SachThamKhao
 *    (không tham số và đầy đủ tham số); các phiên bản themSach() ở tuần này.
 *  - Đa hình lúc chạy: ArrayList<Sach> chứa cả hai loại sách, khi gọi s.xuat(),
 *    s.nhap(sc), s.tinhThanhTien() thì Java tự chạy phiên bản của đúng loại sách.
 */
public class Test {
    private static final DateTimeFormatter DINH_DANG = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    // ===== Các hàm nhập dữ liệu có kiểm tra =====
    private static String docChuoi(Scanner sc, String nhan) {
        System.out.print(nhan + ": ");
        return sc.nextLine().trim();
    }

    private static LocalDate docNgay(Scanner sc) {
        while (true) {
            System.out.print("Ngày nhập (dd/MM/yyyy): ");
            try {
                return LocalDate.parse(sc.nextLine().trim(), DINH_DANG);
            } catch (Exception e) {
                System.out.println("Ngày không hợp lệ, nhập lại.");
            }
        }
    }

    private static double docSoThuc(Scanner sc, String nhan) {
        while (true) {
            System.out.print(nhan + ": ");
            try {
                double d = Double.parseDouble(sc.nextLine().trim());
                if (d >= 0) return d;
            } catch (NumberFormatException e) { }
            System.out.println(nhan + " không hợp lệ, nhập lại.");
        }
    }

    private static int docSoNguyen(Scanner sc, String nhan) {
        while (true) {
            System.out.print(nhan + ": ");
            try {
                int n = Integer.parseInt(sc.nextLine().trim());
                if (n >= 0) return n;
            } catch (NumberFormatException e) { }
            System.out.println(nhan + " không hợp lệ, nhập lại.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ds = new DSSach();

        // Dữ liệu mẫu, mỗi sách thêm bằng một phiên bản themSach() khác nhau
        ds.themSach(new SachGiaoKhoa("GK01", LocalDate.of(2024, 9, 1), 50000, 10, "Giáo dục", "mới"));
        ds.themSach("TK01", LocalDate.of(2024, 10, 1), 80000, 3, "Trẻ", 10000);
        ds.themSach("GK02", LocalDate.of(2024, 9, 5), 40000, 5, "Kim Đồng", "cũ");

        int chon;
        do {
            System.out.println("\n===== QUẢN LÝ SÁCH THƯ VIỆN =====");
            System.out.println("1. Thêm sách tham khảo (thông tin cơ bản + thuế)");
            System.out.println("2. Thêm sách giáo khoa (thông tin cơ bản + tình trạng mới/cũ)");
            System.out.println("3. Thêm sách đã tạo sẵn (tạo đối tượng rồi thêm)");
            System.out.println("4. Xóa sách theo mã");
            System.out.println("5. Cập nhật sách theo mã");
            System.out.println("6. Xuất danh sách sách");
            System.out.println("7. Thống kê theo loại sách");
            System.out.println("8. Tính tổng tiền tất cả sách");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            try {
                chon = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                chon = -1;
            }

            switch (chon) {
                case 1: {
                    String ma = docChuoi(sc, "Mã sách");
                    LocalDate ngay = docNgay(sc);
                    double donGia = docSoThuc(sc, "Đơn giá");
                    int soLuong = docSoNguyen(sc, "Số lượng");
                    String nxb = docChuoi(sc, "Nhà xuất bản");
                    double thue = docSoThuc(sc, "Thuế");
                    ds.themSach(ma, ngay, donGia, soLuong, nxb, thue);
                    break;
                }
                case 2: {
                    String ma = docChuoi(sc, "Mã sách");
                    LocalDate ngay = docNgay(sc);
                    double donGia = docSoThuc(sc, "Đơn giá");
                    int soLuong = docSoNguyen(sc, "Số lượng");
                    String nxb = docChuoi(sc, "Nhà xuất bản");
                    String tinhTrang;
                    while (true) {
                        System.out.print("Tình trạng (1: mới, 2: cũ): ");
                        String t = sc.nextLine().trim();
                        if (t.equals("1")) { tinhTrang = "mới"; break; }
                        if (t.equals("2")) { tinhTrang = "cũ"; break; }
                        System.out.println("Chỉ nhập 1 hoặc 2.");
                    }
                    ds.themSach(ma, ngay, donGia, soLuong, nxb, tinhTrang);
                    break;
                }
                case 3: {
                    System.out.print("Loại sách (1: giáo khoa, 2: tham khảo): ");
                    String loai = sc.nextLine().trim();
                    Sach s;
                    if (loai.equals("1")) s = new SachGiaoKhoa();
                    else if (loai.equals("2")) s = new SachThamKhao();
                    else {
                        System.out.println("Chỉ nhập 1 hoặc 2.");
                        break;
                    }
                    s.nhap(sc);
                    ds.themSach(s);
                    break;
                }
                case 4:
                    System.out.print("Nhập mã sách cần xóa: ");
                    ds.xoa(sc.nextLine().trim());
                    break;
                case 5:
                    System.out.print("Nhập mã sách cần cập nhật: ");
                    ds.capNhat(sc.nextLine().trim(), sc);
                    break;
                case 6:
                    ds.xuat();
                    break;
                case 7:
                    ds.thongKe();
                    break;
                case 8:
                    System.out.println("Tổng tiền tất cả sách: " + String.format("%,.0f", ds.tongTien()));
                    break;
                case 0:
                    System.out.println("Tạm biệt!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }
        } while (chon != 0);
    }
}