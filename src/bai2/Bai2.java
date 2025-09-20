
package bai2;
import java.util.Scanner;
public class Bai2 {
public static void main(String[] args) {
        QLCB qlcb_313 = new QLCB();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Nhap can bo moi");
            System.out.println("2. Tim kiem theo ten");
            System.out.println("3. Hien thi tat ca");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");
            int chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    qlcb_313.nhapCanBo_313();
                    break;
                case 2:
                    System.out.print("Nhap ten can bo muon tim: ");
                    String ten_313 = sc.nextLine();
                    qlcb_313.timTheoTen_313(ten_313);
                    break;
                case 3:
                    qlcb_313.hienThiDS_313();
                    break;
                case 0:
                    System.out.println("Thoat chuong trinh.");
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }
    
}
