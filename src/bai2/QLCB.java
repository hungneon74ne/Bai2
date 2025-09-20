/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai2;

import java.util.ArrayList;
import java.util.Scanner;

class QLCB {
    private ArrayList<CanBo> danhSach_313 = new ArrayList<>();
    private Scanner sc_313 = new Scanner(System.in);

    // Nhap thong tin moi
    public void nhapCanBo_313() {
        System.out.println("Chon loai can bo (1-Cong nhan, 2-Ky su, 3-Nhan vien): ");
        int loai = Integer.parseInt(sc_313.nextLine());

        System.out.print("Nhap ho ten: ");
        String hoTen = sc_313.nextLine();
        System.out.print("Nhap ngay sinh: ");
        String ngaySinh = sc_313.nextLine();
        System.out.print("Nhap gioi tinh: ");
        String gioiTinh = sc_313.nextLine();
        System.out.print("Nhap dia chi: ");
        String diaChi = sc_313.nextLine();

        CanBo cb_313 = null;

        switch (loai) {
            case 1:
                System.out.print("Nhap bac (1-7): ");
                int bac = Integer.parseInt(sc_313.nextLine());
                cb_313 = new CongNhan(hoTen, ngaySinh, gioiTinh, diaChi, bac);
                break;
            case 2:
                System.out.print("Nhap nganh dao tao: ");
                String nganh = sc_313.nextLine();
                cb_313 = new KySu(hoTen, ngaySinh, gioiTinh, diaChi, nganh);
                break;
            case 3:
                System.out.print("Nhap cong viec: ");
                String cv = sc_313.nextLine();
                cb_313 = new NhanVien(hoTen, ngaySinh, gioiTinh, diaChi, cv);
                break;
            default:
                System.out.println("Loai khong hop le!");
                return;
        }

        danhSach_313.add(cb_313);
        System.out.println("Da them can bo thanh cong!\n");
    }

    // Tim kiem theo ho ten
    public void timTheoTen_313(String ten_313) {
        boolean found = false;
        for (CanBo cb : danhSach_313) {
            if (cb.getHoTen().equalsIgnoreCase(ten_313)) {
                cb.hienThi();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Khong tim thay can bo ten: " + ten_313);
        }
    }

    // Hien thi tat ca
    public void hienThiDS_313() {
        for (CanBo cb : danhSach_313) {
            cb.hienThi();
            System.out.println("-----------------");
        }
    }
}
