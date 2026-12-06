package tuan10;

import java.time.LocalDate;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach ds = new DSSach();

        // Dữ liệu mẫu để thử nhanh (có thể xóa 3 dòng này)
        ds.them(new SachGiaoKhoa("GK01", LocalDate.of(2024, 9, 1), 50000, 10, "Giáo dục", "mới"));
        ds.them(new SachGiaoKhoa("GK02", LocalDate.of(2024, 9, 5), 40000, 5, "Kim Đồng", "cũ"));
        ds.them(new SachThamKhao("TK01", LocalDate.of(2024, 10, 1), 80000, 3, "Trẻ", 10000));

        int chon;
        do {
            System.out.println("\n===== QUẢN LÝ SÁCH THƯ VIỆN =====");
            System.out.println("1. Thêm sách giáo khoa");
            System.out.println("2. Thêm sách tham khảo");
            System.out.println("3. Xóa sách theo mã");
            System.out.println("4. Cập nhật sách theo mã");
            System.out.println("5. Xuất danh sách sách");
            System.out.println("6. Thống kê theo loại sách");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            try {
                chon = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                chon = -1;
            }

            switch (chon) {
                case 1:
                    SachGiaoKhoa gk = new SachGiaoKhoa();
                    gk.nhap(sc);
                    ds.them(gk);
                    break;
                case 2:
                    SachThamKhao tk = new SachThamKhao();
                    tk.nhap(sc);
                    ds.them(tk);
                    break;
                case 3:
                    System.out.print("Nhập mã sách cần xóa: ");
                    ds.xoa(sc.nextLine().trim());
                    break;
                case 4:
                    System.out.print("Nhập mã sách cần cập nhật: ");
                    ds.capNhat(sc.nextLine().trim(), sc);
                    break;
                case 5:
                    ds.xuat();
                    break;
                case 6:
                    ds.thongKe();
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